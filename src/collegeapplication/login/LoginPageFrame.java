package collegeapplication.login;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

import collegeapplication.admin.Admin;
import collegeapplication.admin.AdminData;
import collegeapplication.common.DataBaseConnection;

/*
 * Title : LoginPageFrame.java
 * Created by Nikhil Rami
 * Email: raminikhil1234@gmail.com
 * Instagram: @__nikhil24__
 * GitHub: https://github.com/Nikhilr245
 * Purpose : Main login frame
 */
@SuppressWarnings("serial")
public class LoginPageFrame extends JFrame implements ActionListener 
{

	private JPanel contentPane;
	private JButton facultybutton;
	private JButton studentbutton;
	private JButton adminbutton;
	private LoginPanel studentloginpanel,facultyloginpanel,adminloginpanel;
	private boolean adminchanging=false,studentchanging=false,facultychanging=false;
	private int adminpanelx=-2300;
	private int facultypanelx=-900;
	private int studentpanelx=500;
	private int underlinelabelx=280,underlinelabelwidth=140;
	public Timer timer;
	private JLabel underlinelabel;
	private JPanel loginbuttonpanel;
	/**	
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					if(DataBaseConnection.checkconnection())
					{
					LoginPageFrame frame = new LoginPageFrame();
					frame.setVisible(true);
					}
					else
					{
						JOptionPane.showMessageDialog(null, "Start the Database Server first","Error",JOptionPane.ERROR_MESSAGE);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginPageFrame() {
		timer=new Timer(5,this);
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		new collegeapplication.common.ApplicationWindow(this);
        contentPane = new LoginSurface();
        setContentPane(collegeapplication.common.ApplicationWindow.scroll(contentPane));
        Admin ad = new AdminData().getAdminData();
        banner = new JPanel(null);
        banner.setBackground(new Color(0, 115, 119));
        contentPane.add(banner);
        collegeName = new JLabel(ad.getCollageName());
        collegeName.setForeground(Color.WHITE);
        collegeName.setFont(new Font("Segoe UI", Font.BOLD, 30));
        banner.add(collegeName);
        logo = new JLabel();
        logoImage = ad.getProfilePic();
        banner.add(logo);
        studentloginpanel=new LoginPanel("Student",new ImageIcon("./assets/studentlogin.png"),this);
		studentloginpanel.setVisible(true);

		facultyloginpanel=new LoginPanel("Faculty",new ImageIcon("./assets/facultylogin.png"),this);
		facultyloginpanel.setVisible(true);

		adminloginpanel=new LoginPanel("Admin",new ImageIcon("./assets/adminlogin.png"),this);
		adminloginpanel.setVisible(true);

		contentPane.add(studentloginpanel);
		contentPane.add(facultyloginpanel);
		contentPane.add(adminloginpanel);
			
			
			loginbuttonpanel = new JPanel()
					{
						protected void paintComponent(Graphics g)
					    {
					        g.setColor( getBackground() );
					        g.fillRect(0, 0, getWidth(), getHeight());
					        super.paintComponent(g);
					    }
					};
					loginbuttonpanel.setOpaque(false);
					loginbuttonpanel.setBackground(new Color(0,0,0,120));
			loginbuttonpanel.setBounds(500, 189, 420, 40);
			loginbuttonpanel.setLayout(null);
			contentPane.add(loginbuttonpanel);
		
			
		
			adminbutton = new JButton("Admin");
			adminbutton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					activeButton(adminbutton);
					disableButton(facultybutton);
					disableButton(studentbutton);
					adminchanging=true;
					studentchanging=false;
					facultychanging=false;
					timer.start();
				}
			});
			this.buttonStyle(adminbutton);
			adminbutton.setBounds(0, 0, 140, 35);
			loginbuttonpanel.add(adminbutton);
			
			
			facultybutton = new JButton("Faculty");
			facultybutton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					activeButton(facultybutton);
					disableButton(studentbutton);
					disableButton(adminbutton);
					facultychanging=true;
					adminchanging=false;
					studentchanging=false;
					timer.start();
				}
			});
			this.buttonStyle(facultybutton);
			facultybutton.setBounds(140, 0, 140, 35);
			loginbuttonpanel.add(facultybutton);
			
			studentbutton = new JButton("Student");
			studentbutton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					activeButton(studentbutton);
					disableButton(facultybutton);
					disableButton(adminbutton);
					studentchanging=true;
					adminchanging=false;
					facultychanging=false;
					timer.start();
				}
				
			});
			studentbutton.setBounds(280, 0, 140, 35);
			this.buttonStyle(studentbutton);
			loginbuttonpanel.add(studentbutton);
			activeButton(studentbutton);

			underlinelabel = new JLabel("");
			underlinelabel.setBorder(new MatteBorder(3, 0, 0, 0, (Color)Color.CYAN));
			underlinelabel.setBounds(underlinelabelx, 37, underlinelabelwidth, 4);
			loginbuttonpanel.add(underlinelabel);

		
			
			}

    @Override public void actionPerformed(ActionEvent e) {
        if(adminchanging)
			{
				if(adminpanelx==500)
				{
					adminchanging=false;
					timer.stop();
				}
				else
				{
					
					adminpanelx+=50;
					studentpanelx+=50;
					facultypanelx+=50;
					underlinelabelx-=5;
				}
			}
			else if(facultychanging)
			{
				if(facultypanelx==500)
				{
					facultychanging=false;
					timer.stop();
				}
				else
				{
					if(facultypanelx>500)
					{
						adminpanelx-=50;
						studentpanelx-=50;
						facultypanelx-=50;	
						underlinelabelx+=5;
					}
					else
					{
						adminpanelx+=50;
						studentpanelx+=50;
						facultypanelx+=50;
						underlinelabelx-=5;
					}
				}
			}
			else if(studentchanging)
			{
				if(studentpanelx==500)
				{
					studentchanging=false;
					timer.stop();
				}
				else
				{
					
						adminpanelx-=50;
						studentpanelx-=50;
						facultypanelx-=50;
						underlinelabelx+=5;
					
				}
			}
			



			positionForms();
            underlinelabel.setLocation(underlinelabelx, underlinelabel.getY());
			this.repaint();
			
		
	}
	public void buttonStyle(JButton button)
	{
		button.setFocusable(true);
		button.setForeground(Color.WHITE);
		button.setFont(new Font("Segoe UI", Font.BOLD, 15));
		button.setBorder(new EmptyBorder(0,0,0,0));
		button.setBackground(Color.black);
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		button.setOpaque(false);
	
	}
	public void activeButton(JButton button)
	{
		button.setForeground(Color.cyan);
		
	}
	public void disableButton(JButton button)
	{
		button.setForeground(Color.white);
	}
    private final Image background = new ImageIcon("./assets/library.png").getImage();
    private JPanel banner;
    private JLabel collegeName, logo;
    private Image logoImage;

    private class LoginSurface extends JPanel {
        LoginSurface() {
            super(null);
            setPreferredSize(new java.awt.Dimension(440, 570));
        }

        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (background.getWidth(this) <= 0) return;
            int w = background.getWidth(this), h = background.getHeight(this);
            double zoom = Math.max((double)getWidth() / w, (double)getHeight() / h);
            int dw = (int)Math.ceil(w * zoom), dh = (int)Math.ceil(h * zoom);
            ((java.awt.Graphics2D)g).setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION,
                java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(background, (getWidth() - dw) / 2, (getHeight() - dh) / 2, dw, dh, this);
            g.setColor(new Color(5, 36, 49, 110));
            g.fillRect(0, 0, getWidth(), getHeight());
        }

        @Override public void doLayout() {
            int height = Math.max(70, Math.min(96, getHeight() - 500));
            banner.setBounds(0, 0, getWidth(), height);
            int size = height - 32;
            if (logo.getWidth() != size) {
                logo.setBounds(24, 16, size, size);
                logo.setIcon(new ImageIcon(logoImage.getScaledInstance(size, size, Image.SCALE_SMOOTH)));
            }
            collegeName.setBounds(size + 44, 0, getWidth() - size - 54, height);
            loginbuttonpanel.setLocation((getWidth() - 420) / 2, height + (getHeight() - height - 484) / 2);
            positionForms();
        }
    }

    private void positionForms() {
        int center = loginbuttonpanel.getX();
        int y = loginbuttonpanel.getY() + 50;
        // Keep inactive forms off-screen even on wide monitors during the slide animation.
        int step = Math.max(1400, contentPane.getWidth());
        studentloginpanel.setLocation(center + (studentpanelx - 500) * step / 1400, y);
        facultyloginpanel.setLocation(center + (facultypanelx - 500) * step / 1400, y);
        adminloginpanel.setLocation(center + (adminpanelx - 500) * step / 1400, y);
    }

}
