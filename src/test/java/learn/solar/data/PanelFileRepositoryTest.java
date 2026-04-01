package learn.solar.data;

import learn.solar.models.Material;
import learn.solar.models.Panel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PanelFileRepositoryTest {




    static final String TEST_PATH = "./data/panel-test.csv";
    final Panel[] testPanels = new Panel[]{
            new Panel(1, "Main", 2, 2, 2020, Material.CIGS, true),
            new Panel(2, "Upper Hill", 50, 20, 2019, Material.CADMIUM_TELLURIDE, false),
            new Panel(3, "Lower Hill", 1,10, 2022, Material.AMORPHOUS_SILICON, true)
    };

    PanelRepository repository = new PanelFileRepository(TEST_PATH);
    @BeforeEach
    void  setup() throws DataException {
        for (Panel p: repository.findAll()){
            repository.deleteById(p.getId());
        }
        for(Panel p: testPanels){
            repository.add(p);
        }
    }

    @Test
    void shouldFindAll() throws DataException {
        List<Panel> panels = repository.findAll();
        Panel [] actual = panels.toArray(new Panel[panels.size()]);
        assertArrayEquals(testPanels, actual);
    }

    @Test
    void findBySection() throws DataException {
        List<Panel> panels = repository.findBySection("Main");

        assertEquals(1, panels.size());
        assertEquals("Main", panels.get(0).getSection());
    }
    @Test
    void shouldNotReturnNonExistingSection() throws DataException {
        List<Panel> result = repository.findBySection("Non Existing");

        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    void shouldAddPanel() throws DataException {
        Panel panel = new Panel(0, "Main", 5, 5, 2023, Material.MONOCRYSTALLINE_SILICON, true);

        Panel result = repository.add(panel);

        assertNotNull(result);
        assertTrue(result.getId() > 0);

        List<Panel> all = repository.findAll();
        assertEquals(4, all.size());
    }
    @Test
    void shouldNotAddInvalidPanel() throws DataException {
        Panel invalid = new Panel(0, "", -1, -1, 1800, Material.CIGS, true);

        Panel result = repository.add(invalid);

        assertNull(result);
    }

    @Test
    void shouldUpdateExistingPanel() throws DataException {
        Panel panel = repository.findAll().get(0);
        panel.setSection("Updated");

        boolean result = repository.update(panel);

        assertTrue(result);

        Panel updated = repository.findAll().get(0);
        assertEquals("Updated", updated.getSection());
    }
    @Test
    void shouldNotUpdateNonExistingPanel() throws DataException {
        Panel panel = new Panel(999, "Main", 1, 1, 2020, Material.CIGS, true);

        boolean result = repository.update(panel);

        assertFalse(result);
    }

    @Test
    void shouldDeleteExistingPanel() throws DataException {
        int id = repository.findAll().get(0).getId();

        boolean result = repository.deleteById(id);

        assertTrue(result);
        assertEquals(2, repository.findAll().size());
    }
    @Test
    void shouldReturnFalseWhenDeletingNonExistingId() throws DataException {
        boolean result = repository.deleteById(999);

        assertFalse(result);
    }

}