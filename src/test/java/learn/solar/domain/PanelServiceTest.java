package learn.solar.domain;

import learn.solar.data.DataException;
import learn.solar.data.PanelRepositoryDouble;
import learn.solar.models.Material;
import learn.solar.models.Panel;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PanelServiceTest {

    PanelService service = new PanelService(new PanelRepositoryDouble() {
    });

    @Test
    public void shouldNotAddNull() throws DataException {
        PanelResult result = service.add(null);
        assertFalse(result.isSuccess());
    }
    @Test
    public void shouldNotAddInvalidRow() throws DataException {
        Panel panel =  new Panel(0, "Main", 0, 1, 2020, Material.CIGS, true);
        PanelResult  result = service.add(panel);

        assertFalse(result.isSuccess());
    }
    @Test
    public void shouldNotAddDuplicate() throws DataException {
        Panel panel = new Panel(0, "Main", 1, 1, 2020, Material.CADMIUM_TELLURIDE, false);
        PanelResult result = service.add(panel);

        assertFalse(result.isSuccess());
    }

    @Test
    public void findBySection() throws DataException {
        List<Panel> result = service.findBySection("Main");
    }

    @Test
    public void shouldAdd() throws DataException {
        Panel panel = new Panel(2, "Main", 1, 3, 2022, Material.AMORPHOUS_SILICON, false);
        PanelResult result = service.add(panel);

        assertTrue(result.isSuccess());
        assertNotNull(result.getPanel());
    }

    @Test
    public void shouldUpdate() throws DataException {
    Panel panel = service.findBySection("Main").get(0);
    panel.setInstallationYear(2019);

    PanelResult result = service.update(panel);
    assertTrue(result.isSuccess());
    }

    @Test
    public void shouldNotUpdateNonExisting() throws  DataException {
        Panel panel = new Panel(999, "Main", 1, 1, 2021, Material.CIGS, true);
        PanelResult result = service.update(panel);

        assertFalse(result.isSuccess());
    }

    @Test
    public void shouldDeleteById() throws DataException {
        boolean result = service.deleteById(1);

        assertTrue(result);

    }

}