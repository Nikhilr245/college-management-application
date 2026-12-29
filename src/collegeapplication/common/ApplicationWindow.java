package collegeapplication.common;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Rectangle;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public final class ApplicationWindow {
    private static boolean fullScreen = true;
    private final JFrame frame;
    private Rectangle restored;
    private int state = JFrame.MAXIMIZED_BOTH;

    public ApplicationWindow(JFrame frame) {
        this.frame = frame;
        Rectangle screen = frame.getGraphicsConfiguration().getBounds();
        frame.setResizable(true);
        frame.setSize(Math.min(1366, screen.width * 9 / 10), Math.min(740, screen.height * 9 / 10));
        frame.setLocationRelativeTo(null);
        restored = frame.getBounds();
        applyMode();
        bind(KeyEvent.VK_F11, "toggleFullScreen");
        bind(KeyEvent.VK_ESCAPE, "exitFullScreen");
    }

    private void bind(final int key, String action) {
        JComponent root = frame.getRootPane();
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key, 0), action);
        root.getActionMap().put(action, new AbstractAction() {
            @Override public void actionPerformed(ActionEvent event) {
                if (key == KeyEvent.VK_ESCAPE && !frame.isUndecorated()) return;
                if (!frame.isUndecorated()) {
                    state = frame.getExtendedState();
                    if (state == JFrame.NORMAL) restored = frame.getBounds();
                }
                fullScreen = !frame.isUndecorated();
                Component focus = frame.getFocusOwner();
                frame.dispose(); // Swing permits decoration changes only without a native peer.
                applyMode();
                frame.setVisible(true);
                if (focus != null) focus.requestFocusInWindow();
            }
        });
    }

    private void applyMode() {
        frame.setExtendedState(JFrame.NORMAL);
        frame.setUndecorated(fullScreen);
        frame.setBounds(fullScreen ? frame.getGraphicsConfiguration().getBounds() : restored);
        if (!fullScreen) frame.setExtendedState(state);
    }

    public static JScrollPane scroll(Component view) {
        JScrollPane pane = new JScrollPane(view);
        pane.setBorder(null);
        pane.getHorizontalScrollBar().setUnitIncrement(32);
        pane.getVerticalScrollBar().setUnitIncrement(32);
        return pane;
    }

    /** Keep navigation accessible while older fixed-size forms scroll independently. */
    @SuppressWarnings("serial")
    public static final class Dashboard extends JPanel {
        private final JPanel navigation = new JPanel(new BorderLayout(0, 5));
        private final JPanel pages = new JPanel(new BorderLayout());

        public Dashboard() {
            super(new BorderLayout());
            navigation.setBackground(Color.DARK_GRAY);
            navigation.setBorder(BorderFactory.createEmptyBorder(6, 5, 5, 5));
            JScrollPane menu = scroll(navigation);
            menu.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            menu.setPreferredSize(new Dimension(250, 0));
            super.addImpl(menu, BorderLayout.WEST, -1);
            super.addImpl(pages, BorderLayout.CENTER, -1);
        }

        // The three dashboards and their dialogs all use contentPane.add(page).
        @Override protected void addImpl(Component component, Object constraints, int index) {
            if ("profile".equals(constraints)) {
                component.setPreferredSize(new Dimension(240, 63));
                navigation.add(component, BorderLayout.NORTH);
            } else if ("menu".equals(constraints)) {
                JPanel buttons = (JPanel) component;
                buttons.setLayout(new GridLayout(0, 1));
                navigation.add(buttons, BorderLayout.CENTER);
            } else {
                pages.removeAll();
                if (component instanceof HomePanel) {
                    component.setPreferredSize(new Dimension(780, 465));
                    pages.add(scroll(component));
                } else if (component instanceof JScrollPane) {
                    JScrollPane report = (JScrollPane) component;
                    report.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
                    pages.add(report);
                } else {
                    // Preserve absolute coordinates inside legacy forms.
                    component.setPreferredSize(component.getSize());
                    JPanel holder = new JPanel(new GridBagLayout());
                    holder.setBackground(component.getBackground());
                    holder.add(component);
                    pages.add(scroll(holder));
                }
                pages.revalidate();
                pages.repaint();
            }
        }
    }
}
