package sn.lama.l2gl.app.app;

import java.util.*;
import sn.lama.l2gl.app.model.*;
import sn.lama.l2gl.app.service.*;

public class Main {

    public static void main(String[] args) {

        ParcAutoService service = new ParcAutoService();

        Vehicule v1 = new Vehicule("AA-111", 50000, 2018, false);
        Vehicule v2 = new Vehicule("BB-222", 150000, 2010, true);
        Vehicule v3 = new Vehicule("CC-333", 80000, 2015, false);
        Vehicule v4 = new Vehicule("DD-444", 200000, 2005, false);

        List<Vehicule> liste = Arrays.asList(v1, v2, v3, v4);

        Test<Vehicule> disponible = v -> !v.isEnPanne();
        service.filtrerVehicules(liste, disponible);

        Transformation<Vehicule, String> resume =
                v -> v.getImmatriculation() + " km:" + v.getKm();

        service.mapperVehicules(liste, resume);
    }
}
