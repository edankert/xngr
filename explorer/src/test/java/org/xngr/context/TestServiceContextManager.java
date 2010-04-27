package org.xngr.context;

import org.xngr.Marker;

public class TestServiceContextManager extends ServiceContextManager {
	
	public void addMarker(Marker marker) {
		super.add(marker);
	}

	public void removeMarker(Marker marker) {
		super.remove(marker);
	}

}
