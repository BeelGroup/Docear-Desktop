/*
 *  Docear - desktop mind mapping and reference management
 *
 *  This program is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 2 of the License, or
 *  (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package org.freeplane.features.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import javax.swing.UIManager;
import javax.swing.UIDefaults;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;

/**
 * Modern, flat light theme for Docear. The theme is a thin layer on top of
 * FlatLaf: it picks a contemporary UI font, sets the brand accent colour and
 * tunes the control metrics that make the legacy Swing screens look dated
 * (gradients, square controls, cramped rows).
 */
public class ModernLookAndFeel extends FlatLightLaf {
	private static final long serialVersionUID = 1L;

	public static final String NAME = "Docear Modern";
	public static final String CLASS_NAME = ModernLookAndFeel.class.getName();

	/** Font families that ship with common desktops, best first. */
	private static final String[] PREFERRED_FONTS = { "Inter", "Segoe UI", "SF Pro Text", "Noto Sans", "Cantarell",
			"Ubuntu", "DejaVu Sans" };
	private static final int UI_FONT_SIZE = 13;

	/** Docear brand blue, lightened for interactive elements. */
	private static final Color ACCENT = new Color(0x2563EB);

	public ModernLookAndFeel() {
		super();
	}

	/**
	 * Registers the theme so that it shows up in the "Look and Feel" combo box of
	 * the preferences dialog.
	 */
	public static void installLafInfo() {
		final UIManager.LookAndFeelInfo[] infos = UIManager.getInstalledLookAndFeels();
		for (final UIManager.LookAndFeelInfo info : infos) {
			if (CLASS_NAME.equals(info.getClassName())) {
				return;
			}
		}
		FlatLaf.installLafInfo(NAME, ModernLookAndFeel.class);
	}

	@Override
	public UIDefaults getDefaults() {
		final UIDefaults defaults = super.getDefaults();
		addFontDefaults(defaults);
		addColorDefaults(defaults);
		addLayoutDefaults(defaults);
		return defaults;
	}

	private void addFontDefaults(final UIDefaults defaults) {
		final Font uiFont = createUIFont();
		if (uiFont == null) {
			return;
		}
		defaults.put("defaultFont", uiFont);
		// FlatLaf only replaces the stock sizes, the Freeplane screens read
		// some fonts directly.
		defaults.put("OptionPane.messageFont", uiFont);
		defaults.put("OptionPane.buttonFont", uiFont);
		defaults.put("Tree.font", uiFont);
		defaults.put("Table.font", uiFont);
		defaults.put("TabbedPane.font", uiFont);
		defaults.put("TitledBorder.font", uiFont.deriveFont(Font.BOLD));
	}

	private Font createUIFont() {
		final Set<String> available = new HashSet<String>(
				Arrays.asList(GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
		for (final String family : PREFERRED_FONTS) {
			if (available.contains(family)) {
				return new Font(family, Font.PLAIN, UI_FONT_SIZE);
			}
		}
		return null;
	}

	private void addColorDefaults(final UIDefaults defaults) {
		defaults.put("Component.accentColor", ACCENT);
		defaults.put("Component.focusColor", ACCENT);
		defaults.put("Component.focusWidth", 1);
		defaults.put("Component.innerFocusWidth", 1);
		defaults.put("Component.borderColor", new Color(0xD3D8E0));
		defaults.put("Component.disabledBorderColor", new Color(0xE1E5EA));
	}

	private void addLayoutDefaults(final UIDefaults defaults) {
		// Rounded controls, thin scroll bars, roomier rows.
		defaults.put("Component.arc", 8);
		defaults.put("Button.arc", 8);
		defaults.put("TextComponent.arc", 8);
		defaults.put("CheckBox.arc", 4);
		defaults.put("ProgressBar.arc", 8);
		defaults.put("ScrollBar.width", 12);
		defaults.put("ScrollBar.thumbArc", 999);
		defaults.put("ScrollBar.thumbInsets", new java.awt.Insets(2, 2, 2, 2));
		defaults.put("ScrollBar.showButtons", false);
		defaults.put("Tree.rowHeight", 22);
		defaults.put("Tree.paintLines", false);
		defaults.put("Table.rowHeight", 24);
		defaults.put("Table.showHorizontalLines", true);
		defaults.put("Table.showVerticalLines", false);
		defaults.put("TabbedPane.tabHeight", 30);
		defaults.put("TabbedPane.showTabSeparators", true);
		defaults.put("TabbedPane.hasFullBorder", false);
		defaults.put("MenuBar.borderColor", new Color(0xE1E5EA));
		defaults.put("Separator.foreground", new Color(0xE1E5EA));
	}
}
