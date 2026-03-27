package sn.lama.l2gl.app.service;

import java.util.*;
import sn.lama.l2gl.app.model.*;

public class ParcAutoService {

    public List<Vehicule> filtrerVehicules(List<Vehicule> src, Test<Vehicule> regle) {
        List<Vehicule> res = new ArrayList<>();
        for (Vehicule v : src) {
            if (regle.tester(v)) {
                res.add(v);
            }
        }
        return res;
    }

    public List<String> mapperVehicules(List<Vehicule> src, Transformation<Vehicule, String> f) {
        List<String> res = new ArrayList<>();
        for (Vehicule v : src) {
            res.add(f.appliquer(v));
        }
        return res;
    }

    public void appliquerSurVehicules(List<Vehicule> src, Action<Vehicule> action) {
        for (Vehicule v : src) {
            action.executer(v);
        }
    }

    public void trierVehicules(List<Vehicule> src, Comparaison<Vehicule> cmp) {
        src.sort((a, b) -> cmp.comparer(a, b));
    }
}
