/*
 * Copyright 2022 Topicus Onderwijs Eduarte B.V..
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import nl.topicus.eduarte.model.entities.contract.Contract;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

@Path("/hello")
public class GreetingResource {

    SessionFactory sf;

    public GreetingResource( SessionFactory sf) {
        this.sf = sf;
        this.sf.inTransaction(s -> {
            Contract contract = new Contract();
            contract.setCode("a");
            contract.setAanwezigBij("a");
            s.persist(contract);
        });
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        var size = sf.fromTransaction(s -> {
            List<Contract> contracts = s.createQuery("select e from Contract e", Contract.class).getResultList();
            return contracts.size();
        });
        return "Hello Tribe KRD!" + size;
    }
}
