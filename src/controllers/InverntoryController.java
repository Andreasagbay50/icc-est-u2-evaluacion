package controllers;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import models.LabSupply;

public class InverntoryController {
    public Set<LabSupply>filterAndSortSupplyes(List<LabSupply> supplyes , int minimumStock){
    Set<LabSupply> filtrarSupplyes = new TreeSet<>((s1 , s2)->{
      int compararSupplyes = Integer.compare(s2.getStock(), s1.getStock());
      if (compararSupplyes !=0){
        return compararSupplyes;
      }else{
        return s1.getManager().compareToIgnoreCase(s2.getManager());
      }

    });
    for(LabSupply supply : supplyes){
        if(supply.getStock()>= minimumStock){
          filtrarSupplyes.add(supply);
          
  }
  
}
    return filtrarSupplyes;
  }
  public Map<String , Set<String>> groupCodesByStrock(List<LabSupply>supplies){
    Map<String , Set<String>> grupos = new TreeMap<>();
    grupos.put("HAIH", new TreeSet<>());
    grupos.put("MEDIUM", new TreeSet<>());
    grupos.put("LOW", new TreeSet<>());

    for(LabSupply labSupply : supplies){
      String supp = labSupply.getCode().substring(3);
      if(labSupply.getStock()>=50){
        grupos.get("HAIH").add(supp);
      }else if(labSupply.getStock()>=20){
        grupos.get("MEDIUM").add(supp);

      }else if(labSupply.getStock()<50){
        grupos.get("MEDIUM").add(supp);
    }else 
    if(labSupply.getStock()<20){
        grupos.get("LOW").add(supp);

    }
  }
    return grupos;
}
}

  
  

  


