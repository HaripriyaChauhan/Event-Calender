package ui;

import model.User;
import model.Guest;
import model.Event;
import dao.EventDAO;

import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.util.List;

public class CalendarUI extends JFrame {
    private JPanel calendarPanel;
    private EventDAO eventDAO;
    private User adminUser;
    private Guest guestUser;

    private int month, year;
    private JLabel lblMonthYear;

    public CalendarUI(User admin){
        this.adminUser = admin;
        initUI();
    }

    public CalendarUI(Guest guest){
        this.guestUser = guest;
        initUI();
    }

    private void initUI(){
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch(Exception e){ e.printStackTrace(); }

        this.eventDAO = new EventDAO();

        LocalDate today = LocalDate.now();
        month = today.getMonthValue();
        year = today.getYear();

        setTitle("Cafeteria Calendar");
        setSize(900,650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel: Month name + navigation
        JPanel topPanel = new JPanel(new BorderLayout());
        JButton prev = new JButton("<");
        JButton next = new JButton(">");
        lblMonthYear = new JLabel(getMonthYearText(), SwingConstants.CENTER);
        lblMonthYear.setFont(new Font("Arial", Font.BOLD, 24));

        prev.addActionListener(e -> {
            month--;
            if(month < 1){ month = 12; year--; }
            refreshCalendar();
            lblMonthYear.setText(getMonthYearText());
        });

        next.addActionListener(e -> {
            month++;
            if(month > 12){ month = 1; year++; }
            refreshCalendar();
            lblMonthYear.setText(getMonthYearText());
        });

        topPanel.add(prev, BorderLayout.WEST);
        topPanel.add(lblMonthYear, BorderLayout.CENTER);
        topPanel.add(next, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Calendar grid
        calendarPanel = new JPanel(new GridLayout(0,7,5,5));
        calendarPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(calendarPanel, BorderLayout.CENTER);

        refreshCalendar();
    }

    private String getMonthYearText(){
        return Month.of(month).name() + " " + year;
    }

    private void refreshCalendar(){
        calendarPanel.removeAll();

        String[] days = {"Sun","Mon","Tue","Wed","Thu","Fri","Sat"};
        for(String d : days){
            JLabel lbl = new JLabel(d, SwingConstants.CENTER);
            lbl.setFont(new Font("Arial", Font.BOLD, 14));
            lbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            calendarPanel.add(lbl);
        }

        LocalDate firstDay = LocalDate.of(year, month, 1);
        int startDay = firstDay.getDayOfWeek().getValue() % 7; // Sunday=0
        int daysInMonth = firstDay.lengthOfMonth();

        List<Event> events = null;
        try { events = eventDAO.getAllEvents(); } catch(Exception e){ e.printStackTrace(); }

        // Empty labels for days before first day
        for(int i=0;i<startDay;i++) calendarPanel.add(new JLabel(""));

        // Add buttons for each day
        for(int day=1; day<=daysInMonth; day++){
            LocalDate date = LocalDate.of(year, month, day);
            JButton btn = new JButton("<html>"+day+"</html>");
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setVerticalAlignment(SwingConstants.TOP);
            btn.setFont(new Font("Arial", Font.PLAIN, 12));
            btn.setMargin(new Insets(5,5,5,5));

            boolean hasEvent = false;
            if(events != null){
                for(Event ev : events){
                    if(ev.getEventDate().equals(date)){
                        btn.setText("<html>"+day+"<br>"+ev.getDescription()+"</html>");
                        hasEvent = true;
                    }
                }
            }

            // Highlight event dates
            if(hasEvent){
                btn.setBackground(Color.YELLOW);
            } else {
                btn.setBackground(Color.WHITE);
            }
            btn.setOpaque(true);
            btn.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            btn.addActionListener(ae -> dayClicked(date));
            calendarPanel.add(btn);
        }

        calendarPanel.revalidate();
        calendarPanel.repaint();
    }

    private void dayClicked(LocalDate date){
        if(adminUser != null){
            String action = JOptionPane.showInputDialog("Enter action: add/update/delete/view (a/u/d/v)");
            if(action==null) return;

            try{
                if(action.equalsIgnoreCase("a")){
                    String desc = JOptionPane.showInputDialog("Enter description for "+date+":");
                    if(desc != null && !desc.isEmpty()){
                        eventDAO.addEvent(new Event(0,desc,date), adminUser.getUserId());
                    }
                } else if(action.equalsIgnoreCase("u")){
                    String idStr = JOptionPane.showInputDialog("Event ID to update:");
                    int id = Integer.parseInt(idStr);
                    String desc = JOptionPane.showInputDialog("New description:");
                    eventDAO.updateEvent(new Event(id,desc,date));
                } else if(action.equalsIgnoreCase("d")){
                    String idStr = JOptionPane.showInputDialog("Event ID to delete:");
                    int id = Integer.parseInt(idStr);
                    eventDAO.deleteEvent(id);
                } else if(action.equalsIgnoreCase("v")){
                    showDescription(date);
                }
                refreshCalendar();
            } catch(Exception e){ e.printStackTrace(); }
        } else if(guestUser != null){
            showDescription(date);
        }
    }

    private void showDescription(LocalDate date){
        try{
            List<Event> events = eventDAO.getAllEvents();
            StringBuilder sb = new StringBuilder();
            for(Event ev: events){
                if(ev.getEventDate().equals(date)){
                    sb.append(ev.getDescription()).append("\n");
                }
            }
            if(sb.length()==0) sb.append("No events.");
            JOptionPane.showMessageDialog(this, sb.toString(), date.toString(), JOptionPane.INFORMATION_MESSAGE);
        } catch(Exception e){ e.printStackTrace(); }
    }
}

