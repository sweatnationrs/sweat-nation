package com.sweatnation;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.runelite.client.util.Filepath;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Aktivitetsloggen for gruppa. Lagres i plugin-mappa (.runelite/plugin-data/sweatnation/) per gruppe,
 * så historikken er der neste gang du logger inn. All fillesing og -skriving går gjennom RuneLite sin
 * Filepath, som er påkrevd for plugins på Plugin Hub.
 */
public class ActivityLog
{
	private static final Logger log = LoggerFactory.getLogger(ActivityLog.class);
	private static final int MAX = 500;
	private static final Type LIST_TYPE = new TypeToken<List<ActivityEvent>>() { }.getType();

	private final Gson gson;
	private final Filepath dir;
	private final Map<String, ActivityEvent> events = new LinkedHashMap<>();
	private Filepath file;
	private volatile boolean dirty;

	public ActivityLog(Gson gson, Filepath dir)
	{
		this.gson = gson;
		this.dir = dir;
	}

	/** Bytt til loggen for en gruppe (eller ingen). */
	public synchronized void open(String groupCode)
	{
		events.clear();
		dirty = false;
		if (groupCode == null || dir == null)
		{
			file = null;
			return;
		}
		String safe = groupCode.toLowerCase().replaceAll("[^a-z0-9-]+", "_");
		file = dir.join("historikk-" + safe + ".json");
		if (!file.isFile())
		{
			return;
		}
		try (BufferedReader r = file.openBufferedReader())
		{
			List<ActivityEvent> list = gson.fromJson(r, LIST_TYPE);
			if (list != null)
			{
				for (ActivityEvent e : list)
				{
					if (e != null && e.id != null)
					{
						events.put(e.id, e);
					}
				}
			}
		}
		catch (Exception e)
		{
			log.warn("SWEAT NATION: kunne ikke lese historikk", e);
		}
	}

	/** Legger til en hendelse. Returnerer false hvis den allerede finnes. */
	public synchronized boolean add(ActivityEvent e)
	{
		if (e == null || e.id == null || events.containsKey(e.id))
		{
			return false;
		}
		events.put(e.id, e);
		while (events.size() > MAX)
		{
			String oldest = null;
			long t = Long.MAX_VALUE;
			for (ActivityEvent x : events.values())
			{
				if (x.time < t)
				{
					t = x.time;
					oldest = x.id;
				}
			}
			events.remove(oldest);
		}
		dirty = true;
		return true;
	}

	/** Nyeste først. */
	public synchronized List<ActivityEvent> list()
	{
		List<ActivityEvent> l = new ArrayList<>(events.values());
		l.sort((a, b) -> Long.compare(b.time, a.time));
		return l;
	}

	/** Mine siste hendelser, for å synkronisere nykommere. */
	public synchronized List<ActivityEvent> latestBy(String player, int max)
	{
		List<ActivityEvent> out = new ArrayList<>();
		for (ActivityEvent e : list())
		{
			if (player.equals(e.player))
			{
				out.add(e);
				if (out.size() >= max)
				{
					break;
				}
			}
		}
		Collections.reverse(out);
		return out;
	}

	public synchronized void clear()
	{
		events.clear();
		dirty = true;
	}

	/** Fjerner hendelser eldre enn cutoff (epoch ms). Returnerer true hvis noe ble fjernet. */
	public synchronized boolean pruneBefore(long cutoff)
	{
		boolean removed = events.values().removeIf(e -> e == null || e.time < cutoff);
		if (removed)
		{
			dirty = true;
		}
		return removed;
	}

	/** Skriver til disk hvis noe er endret. Kalles fra en bakgrunnstråd. */
	public void saveIfDirty()
	{
		Filepath f;
		String json;
		synchronized (this)
		{
			if (!dirty || file == null)
			{
				return;
			}
			dirty = false;
			f = file;
			json = gson.toJson(new ArrayList<>(events.values()), LIST_TYPE);
		}
		try
		{
			dir.createDirectories();
			f.write(json);
		}
		catch (Exception e)
		{
			log.warn("SWEAT NATION: kunne ikke lagre historikk", e);
		}
	}
}
