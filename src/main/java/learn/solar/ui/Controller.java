package learn.solar.ui;

import learn.solar.data.DataException;
import learn.solar.domain.PanelResult;
import learn.solar.domain.PanelService;
import learn.solar.models.Panel;

import java.util.List;

public class Controller {

    private final PanelService service;
    private final View view;

    public Controller(PanelService service, View view){
        this.service = service;
        this.view = view;
    }
    public void run() throws DataException {
        view.displayHeader();

        boolean running = true;

        while(running) {

            int choice = view.selectMenuOption();
            switch (choice) {
                case 1:
                    viewBySection();
                    break;
                case 2:
                    addPanel();
                    break;
                case 3:
                    updatePanel();
                    break;
                case 4:
                    deletePanel();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    view.displayMessage("Invalid Option.");
                    break;
            }
        }
        view.displayMessage("Exiting Solar Panel Management, Goodbye.");
    }

    //MENU OPTIONS

    private void viewBySection(){
        try{
            List<String> sections = service.findAllSections();
            String section = view.chooseSection(sections);

            List<Panel> panels = service.findBySection(section);
            view.displayPanels(panels);
        }catch (Exception ex){
            view.displayMessage("Error: "+ ex.getMessage());
        }
    }

    private void addPanel() throws DataException {
        List<String> sections = service.findAllSections();

        Panel panel = view.makePanel();

        try {
            PanelResult result = service.add(panel);
            if(result.isSuccess()){
                view.displayMessage("Panel Added Successfully.\n");
            }else {
                view.displayErrors(result.getMessages());
            }
        }catch (Exception ex){
            view.displayMessage("Error: " + ex.getMessage());
        }
    }

    private void updatePanel() throws DataException {
        try {
            // Get section
            List<String> sections = service.findAllSections();
            String section = view.chooseSection(sections);

            // Get panels section
            List<Panel> panels = service.findBySection(section);

            // Display panels and choose one
            if (panels.isEmpty()) {
                view.displayMessage("No panels found in section: " + section);
                return; // abort
            }
            view.displayPanels(panels);
            int id = view.promptId();

            // Find  panel
            Panel panelToUpdate = null;
            for (Panel p : panels) {
                if (p.getId() == id) {
                    panelToUpdate = p;
                    break;
                }
            }
            if (panelToUpdate == null) {
                view.displayMessage("Invalid panel ID.");
                return;
            }

            // Store updated values
            Panel updatedPanel = view.editPanel(panelToUpdate);


            PanelResult result = service.update(updatedPanel);


            if (result.isSuccess()) {
                view.displayMessage("Panel Updated Successfully:\n");
                view.displayPanels(List.of(updatedPanel));
            } else {
                view.displayErrors(result.getMessages());
            }

        } catch (Exception ex) {
            view.displayMessage("Error: " + ex.getMessage());
        }
    }

    private void deletePanel() {
        try {
            // Get section
            List<String> sections = service.findAllSections();
            String section = view.chooseSection(sections);

            // Get panels in section
            List<Panel> panels = service.findBySection(section);

            if (panels.isEmpty()) {
                view.displayMessage("No panels found in section: " + section);
                return; // abort
            }

            // Display panels choose one
            view.displayPanels(panels);
            int id = view.promptId(); //


            boolean success = service.deleteById(id);


            if (success) {
                view.displayMessage("Panel Deleted Successfully.");
            } else {
                view.displayMessage("Panel not found. Deletion failed.");
            }

        } catch (Exception ex) {
            view.displayMessage("Error: " + ex.getMessage());
        }
    }
}
