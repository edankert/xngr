/**
 * 
 */
package org.xngr.explorer;

import java.io.File;
import java.text.Collator;
import java.util.Comparator;

import javax.swing.filechooser.FileSystemView;

final class FileComparator implements Comparator<File> {
	private static Collator collator = Collator.getInstance();
	private static FileSystemView fileSystemView = FileSystemView.getFileSystemView();

	public int compare(File f1, File f2) {
		if (fileSystemView.isDrive(f1)) {
			if (fileSystemView.isDrive(f2)) {
				// return
				// fileSystemView.getSystemDisplayName(f1).toLowerCase().compareTo(fileSystemView.getSystemDisplayName(f2).toLowerCase());
				return collator.compare(f1.getName(), f2.getName());
			} else {
				return -1;
			}

		} else if (f1.isDirectory()) {
			if (f2.isDirectory()) {
				// return
				// fileSystemView.getSystemDisplayName(f1).toLowerCase().compareTo(fileSystemView.getSystemDisplayName(f2).toLowerCase());
				return collator.compare(f1.getName(), f2.getName());
			} else {
				return -1;
			}
		} else if (f2.isDirectory()) {
			return +1;
		} else {
			return collator.compare(f1.getName(), f2.getName());
		}
	}
}