package gdp2.pv.service;

import gdp2.pv.model.*;
import org.junit.jupiter.api.*;

import java.time.*;
import java.time.format.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class PartnervermittlungCopyTest {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    PartnervermittlungCopy partnervermittlungCopy = new PartnervermittlungCopy();
    Profil profil1;
    Profil profil2;

    UUID uuid1 = UUID.randomUUID();
    UUID uuid2 = UUID.randomUUID();
    @BeforeEach
    void setUp(){
        profil1 = new Profil();
        profil1.setUUID(uuid1);
        profil1.setName("Tim");
        profil1.setDateOfBirth(LocalDate.parse("17.03.2001", formatter));
        profil1.setGender("male");
        profil1.setLocation("Wanna");
        profil1.setRelationshipStatus("single");
        profil1.setOccupation("sdsd");
        profil1.setSmoker(false);
        profil1.setEducationLevel("sdsd");
        profil1.setAboutMe("sdsd");

        profil2 = new Profil();
        profil2.setUUID(uuid2);
        profil2.setName("Dennis");
        profil2.setDateOfBirth(LocalDate.parse("31.07.2006", formatter));
        profil2.setGender("female");
        profil2.setLocation("Otterndorf");
        profil2.setRelationshipStatus("taken");
        profil2.setOccupation("sds");
        profil2.setSmoker(true);
        profil2.setEducationLevel("sdsd");
        profil2.setAboutMe("sdsd");

        partnervermittlungCopy.fillArray(profil1);
        partnervermittlungCopy.fillArray(profil2);
    }

    @Test
    void alterBerechnen() {
        assertEquals(1, partnervermittlungCopy.alterBerechnen(profil1.getDateOfBrith()));
    }
}