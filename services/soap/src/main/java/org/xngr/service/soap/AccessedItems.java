/*
 * $Id: AccessedItems.java,v 1.1.1.1 2002/06/23 18:19:07 edankert Exp $
 *
 * Copyright (c) 2002, Edwin Dankert, All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without 
 * modification, are permitted provided that the following conditions are met:
 * * Redistributions of source code must retain the above copyright notice, 
 *	 this list of conditions and the following disclaimer.
 * * Redistributions in binary form must reproduce the above copyright 
 * 	 notice, this list of conditions and the following disclaimer in the 
 *	 documentation and/or other materials provided with the distribution. 
 * * Neither the name of 'Edwin Dankert' nor the names of its contributors 
 *	 may  be used to endorse or promote products derived from this software 
 *	 without specific prior written permission. 
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" 
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE 
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE 
 * ARE DISCLAIMED. IN NO EVENT SHALL THE REGENTS OR CONTRIBUTORS BE LIABLE FOR 
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL 
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR 
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER 
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, 
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE 
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.xngr.service.soap;

import java.util.ArrayList;
import java.util.List;

/**
 * Keeps a list of items that are accessed, starting with the last accessed
 * item.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/06/23 18:19:07 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class AccessedItems {
	private List<String> items = null;
	private int max = 0;

	/**
	 * Constructs the List of accessed items and initialises it with a maximum
	 * number of accessable items.
	 * 
	 * @param max
	 *            the maximum number of items in the list.
	 */
	public AccessedItems(int max) {
		this.max = max;
		items = new ArrayList<String>();
	}

	/**
	 * Puts an item at the top the list.
	 * 
	 * @param item
	 *            the item to put on the list.
	 */
	public void put(String item) {

		if (item != null && item.length() > 0) {
			int index = -1;

			for (int i = 0; (i < items.size()) && (index == -1); i++) {
				if (((String) items.get(i)).equals(item)) {
					index = i;
				}
			}

			if (index != -1) {
				items.remove(index);
			}

			items.add(0, item);

			if (items.size() > max) {
				items.remove(max);
			}
		}
	}

	/**
	 * Returns the list of Items
	 * 
	 * @return the item list.
	 */
	public List<String> get() {
		List<String> result = new ArrayList<String>(items);
		return result;
	}
}
