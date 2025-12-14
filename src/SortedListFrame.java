import javax.swing.*;
import java.awt.*;

public class SortedListFrame extends JFrame {
    private JTextArea outputTA;
    private JPanel inputPnl;
    private SortedList sortedList;
    private JTextField inputTF;

    public SortedListFrame() {
        sortedList = new SortedList();

        setTitle("Sorted Array List");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        outputTA = new JTextArea(15, 40);
        outputTA.setEditable(false);
        outputTA.setLineWrap(true);
        outputTA.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(outputTA);
        add(scrollPane, BorderLayout.CENTER);

        inputPnl = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        inputTF = new JTextField(20);

        JButton addBtn = new JButton("Add");
        JButton searchBtn = new JButton("Search");
        JButton clearBtn = new JButton("Clear");

        inputPnl.add(inputTF);
        inputPnl.add(addBtn);
        inputPnl.add(searchBtn);
        inputPnl.add(clearBtn);

        add(inputPnl, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addItem());
        searchBtn.addActionListener(e -> searchItem());
        clearBtn.addActionListener(e -> clear());

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }


    private void addItem(){
        String input = inputTF.getText().trim();

        if(!input.isEmpty()){
            sortedList.addString(input);
            outputTA.append("Added: " + input + "\n");
            outputTA.append("Current List: " + sortedList.getList() + "\n");
            inputTF.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Please enter a valid string");
        }
    }

    private void searchItem(){
        String input = inputTF.getText().trim();

        if(!input.isEmpty()){
            int index = sortedList.binarySearch(input);
            if (index >= 0){
                outputTA.append("Found: " + input + " at index " + (index + 1) + "\n");
            } else{
                outputTA.append(input + " cannot be found");
            }
        } else{
            JOptionPane.showMessageDialog(this, "Please enter a valid string");
        }
    }

    private void clear(){
        sortedList.clearList();
        outputTA.setText("");
    }
}
