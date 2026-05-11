package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import nl.topicus.eduarte.model.entities.adres.Adres;
import nl.topicus.eduarte.model.entities.adres.SoortContactgegeven;
import nl.topicus.eduarte.model.entities.bijlage.Bijlage;
import nl.topicus.eduarte.model.entities.bijlage.DocumentCategorie;
import nl.topicus.eduarte.model.entities.bijlage.DocumentType;
import nl.topicus.eduarte.model.entities.bpv.BPVBedrijfsgegeven;
import nl.topicus.eduarte.model.entities.bpv.BPVCriteria;
import nl.topicus.eduarte.model.entities.bpv.BPVInschrijving;
import nl.topicus.eduarte.model.entities.bpv.BPVKandidaat;
import nl.topicus.eduarte.model.entities.bpv.BPVPlaats;
import nl.topicus.eduarte.model.entities.contract.Contract;
import nl.topicus.eduarte.model.entities.contract.ContractOnderdeel;
import nl.topicus.eduarte.model.entities.contract.ContractVerplichting;
import nl.topicus.eduarte.model.entities.contract.SoortContract;
import nl.topicus.eduarte.model.entities.contract.TypeFinanciering;
import nl.topicus.eduarte.model.entities.curriculum.Curriculum;
import nl.topicus.eduarte.model.entities.dbs.bijzonderheden.Bijzonderheid;
import nl.topicus.eduarte.model.entities.dbs.bijzonderheden.BijzonderheidCategorie;
import nl.topicus.eduarte.model.entities.dbs.bijzonderheden.Hulpmiddel;
import nl.topicus.eduarte.model.entities.dbs.gedrag.Incident;
import nl.topicus.eduarte.model.entities.dbs.gedrag.IncidentCategorie;
import nl.topicus.eduarte.model.entities.dbs.gedrag.Notitie;
import nl.topicus.eduarte.model.entities.dbs.testen.TestCategorie;
import nl.topicus.eduarte.model.entities.dbs.testen.TestDefinitie;
import nl.topicus.eduarte.model.entities.dbs.trajecten.Aanleiding;
import nl.topicus.eduarte.model.entities.dbs.trajecten.GesprekSoort;
import nl.topicus.eduarte.model.entities.dbs.trajecten.TaakSoort;
import nl.topicus.eduarte.model.entities.dbs.trajecten.Traject;
import nl.topicus.eduarte.model.entities.dbs.trajecten.TrajectSoort;
import nl.topicus.eduarte.model.entities.dbs.trajecten.TrajectStatusSoort;
import nl.topicus.eduarte.model.entities.examen.ExamenWorkflow;
import nl.topicus.eduarte.model.entities.examen.Examendeelname;
import nl.topicus.eduarte.model.entities.groep.Groep;
import nl.topicus.eduarte.model.entities.groep.Groepsdeelname;
import nl.topicus.eduarte.model.entities.groep.Groepstype;
import nl.topicus.eduarte.model.entities.hogeronderwijs.Fase;
import nl.topicus.eduarte.model.entities.hogeronderwijs.Inschrijvingsverzoek;
import nl.topicus.eduarte.model.entities.hogeronderwijs.Instroommoment;
import nl.topicus.eduarte.model.entities.inschrijving.Bekostigingsperiode;
import nl.topicus.eduarte.model.entities.inschrijving.OnderwijsproductAfname;
import nl.topicus.eduarte.model.entities.inschrijving.Plaatsing;
import nl.topicus.eduarte.model.entities.inschrijving.RedenUitschrijving;
import nl.topicus.eduarte.model.entities.inschrijving.Schooladvies;
import nl.topicus.eduarte.model.entities.inschrijving.SoortVooropleiding;
import nl.topicus.eduarte.model.entities.inschrijving.Verbintenis;
import nl.topicus.eduarte.model.entities.inschrijving.Vooropleiding;
import nl.topicus.eduarte.model.entities.kenmerk.Kenmerk;
import nl.topicus.eduarte.model.entities.kenmerk.KenmerkCategorie;
import nl.topicus.eduarte.model.entities.landelijk.Cohort;
import nl.topicus.eduarte.model.entities.landelijk.Gemeente;
import nl.topicus.eduarte.model.entities.landelijk.Land;
import nl.topicus.eduarte.model.entities.landelijk.Nationaliteit;
import nl.topicus.eduarte.model.entities.landelijk.Plaats;
import nl.topicus.eduarte.model.entities.landelijk.Provincie;
import nl.topicus.eduarte.model.entities.landelijk.Verblijfsvergunning;
import nl.topicus.eduarte.model.entities.landelijk.Voorvoegsel;
import nl.topicus.eduarte.model.entities.onderwijsproduct.Aggregatieniveau;
import nl.topicus.eduarte.model.entities.onderwijsproduct.Gebruiksmiddel;
import nl.topicus.eduarte.model.entities.onderwijsproduct.Leerstijl;
import nl.topicus.eduarte.model.entities.onderwijsproduct.Onderwijsproduct;
import nl.topicus.eduarte.model.entities.onderwijsproduct.OnderwijsproductAanbod;
import nl.topicus.eduarte.model.entities.onderwijsproduct.SoortOnderwijsproduct;
import nl.topicus.eduarte.model.entities.onderwijsproduct.SoortPraktijklokaal;
import nl.topicus.eduarte.model.entities.onderwijsproduct.TypeLocatie;
import nl.topicus.eduarte.model.entities.onderwijsproduct.TypeToets;
import nl.topicus.eduarte.model.entities.onderwijsproduct.Verbruiksmiddel;
import nl.topicus.eduarte.model.entities.opleiding.Opleiding;
import nl.topicus.eduarte.model.entities.opleiding.Team;
import nl.topicus.eduarte.model.entities.organisatie.Brin;
import nl.topicus.eduarte.model.entities.organisatie.ExterneOrganisatie;
import nl.topicus.eduarte.model.entities.organisatie.Instelling;
import nl.topicus.eduarte.model.entities.organisatie.Locatie;
import nl.topicus.eduarte.model.entities.organisatie.ModuleAfname;
import nl.topicus.eduarte.model.entities.organisatie.OrganisatieEenheid;
import nl.topicus.eduarte.model.entities.organisatie.SoortExterneOrganisatie;
import nl.topicus.eduarte.model.entities.organisatie.SoortOrganisatieEenheid;
import nl.topicus.eduarte.model.entities.participatie.AbsentieReden;
import nl.topicus.eduarte.model.entities.participatie.AfspraakType;
import nl.topicus.eduarte.model.entities.participatie.Budget;
import nl.topicus.eduarte.model.entities.participatie.Maatregel;
import nl.topicus.eduarte.model.entities.participatie.Periode;
import nl.topicus.eduarte.model.entities.participatie.PeriodeIndeling;
import nl.topicus.eduarte.model.entities.participatie.Vakantie;
import nl.topicus.eduarte.model.entities.personen.Deelnemer;
import nl.topicus.eduarte.model.entities.personen.ExterneOrganisatieContactPersoon;
import nl.topicus.eduarte.model.entities.personen.Functie;
import nl.topicus.eduarte.model.entities.personen.Medewerker;
import nl.topicus.eduarte.model.entities.personen.Persoon;
import nl.topicus.eduarte.model.entities.personen.PersoonAdres;
import nl.topicus.eduarte.model.entities.personen.PersoonContactgegeven;
import nl.topicus.eduarte.model.entities.personen.RedenUitDienst;
import nl.topicus.eduarte.model.entities.personen.RelatieSoort;
import nl.topicus.eduarte.model.entities.productregel.Productregel;
import nl.topicus.eduarte.model.entities.productregel.SoortProductregel;
import nl.topicus.eduarte.model.entities.rapportage.DocumentTemplate;
import nl.topicus.eduarte.model.entities.resultaatstructuur.Resultaatstructuur;
import nl.topicus.eduarte.model.entities.resultaatstructuur.ResultaatstructuurCategorie;
import nl.topicus.eduarte.model.entities.resultaatstructuur.Schaal;
import nl.topicus.eduarte.model.entities.resultaatstructuur.Toets;
import nl.topicus.eduarte.model.entities.security.authentication.AccountRol;
import nl.topicus.eduarte.model.entities.security.authorization.Recht;
import nl.topicus.eduarte.model.entities.security.authorization.Rol;
import nl.topicus.eduarte.model.entities.settings.LoginSetting;
import nl.topicus.eduarte.model.entities.settings.PasswordSetting;
import nl.topicus.eduarte.model.entities.sidebar.Bookmark;
import nl.topicus.eduarte.model.entities.signalering.Signaal;
import nl.topicus.eduarte.model.entities.taxonomie.Deelgebied;
import nl.topicus.eduarte.model.entities.taxonomie.Taxonomie;
import nl.topicus.eduarte.model.entities.taxonomie.TaxonomieElementType;
import nl.topicus.eduarte.model.entities.taxonomie.Verbintenisgebied;
import nl.topicus.eduarte.model.entities.vrijevelden.VrijVeld;
import nl.topicus.eduarte.model.entities.vrijevelden.VrijVeldKeuzeOptie;
import org.acme.dto.FruitDTO;
import org.acme.mapping.FruitMapper;
import org.acme.repository.FruitRepository;
import org.hibernate.SessionFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static jakarta.transaction.Transactional.TxType.SUPPORTS;

@ApplicationScoped
public class FruitService {
  private final FruitRepository fruitRepository;
  private final SessionFactory sessionFactory;

  public FruitService(FruitRepository fruitRepository, SessionFactory sessionFactory) {
    this.fruitRepository = fruitRepository;
    this.sessionFactory = sessionFactory;
  }

  @Transactional(SUPPORTS)
  public List<FruitDTO> getAllFruits() {
    return this.fruitRepository.listAll().stream()
            .map(FruitMapper::map)
            .toList();
  }

  @Transactional(SUPPORTS)
  public Optional<FruitDTO> getFruitByName(String name) {
    return this.fruitRepository.findByName(name)
            .map(FruitMapper::map);
  }

  @Transactional
  public FruitDTO createFruit(FruitDTO fruitDTO) {
    var fruit = FruitMapper.map(fruitDTO);
    this.fruitRepository.persist(fruit);
    return FruitMapper.map(fruit);
  }
}
