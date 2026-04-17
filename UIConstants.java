/* 
 * Purpose: UI constants 
 * Location: src/main/java/com/habittracker/ui/UIConstants.java 
 */ 

package com.habittracker.ui;

import com.habittracker.util.Constants;
import java.awt.Dimension;
import javax.swing.border.Border;
import javax.swing.BorderFactory;

public class UIConstants {
    public static final Dimension SIDEBAR_DIMENSION = new Dimension(220, Constants.WINDOW_HEIGHT);
    public static final Dimension HEADER_DIMENSION = new Dimension(Constants.WINDOW_WIDTH, 60);
    public static final Dimension STATUS_DIMENSION = new Dimension(Constants.WINDOW_WIDTH, 30);
    
    public static final int PADDING_SMALL = 8;
    public static final int PADDING_NORMAL = 16;
    public static final int PADDING_LARGE = 24;
    
    public static final Border EMPTY_BORDER_NORMAL = BorderFactory.createEmptyBorder(PADDING_NORMAL, PADDING_NORMAL, PADDING_NORMAL, PADDING_NORMAL);
    public static final Border EMPTY_BORDER_SMALL = BorderFactory.createEmptyBorder(PADDING_SMALL, PADDING_SMALL, PADDING_SMALL, PADDING_SMALL);
}
