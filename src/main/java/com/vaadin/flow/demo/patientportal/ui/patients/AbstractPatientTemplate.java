/*
 * Copyright 2000-2023 Vaadin Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */

package com.vaadin.flow.demo.patientportal.ui.patients;

import java.util.Optional;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;

import com.vaadin.demo.entities.Patient;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.demo.patientportal.service.PatientService;
import com.vaadin.flow.demo.patientportal.ui.LoginView;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;

/**
 * Superclass for all of the patient-specific {@link LitTemplate}-views,
 * that have a {@link Patient} bound as a JSON property and have the
 * patient's id in their URL.
 *
 * @author Vaadin Ltd
 *
 */
public abstract class AbstractPatientTemplate extends LitTemplate implements HasUrlParameter<Long> {

    private Patient patient;

    @Autowired
    private transient PatientService patientService;

    @Override
    public void setParameter(BeforeEvent event, Long patientId) {
        if (UI.getCurrent().getSession().getAttribute("login") == null) {
            event.rerouteTo(LoginView.class);
            UI.getCurrent().navigate(LoginView.class);
            return;
        }
        Optional<Patient> optionalPatient = patientService.getPatient(patientId);
        if (optionalPatient.isPresent()) {
            loadPatient(optionalPatient.get());
        } else {
            String msg = "Patient with id " + patientId + " was not found.";
            Logger.getLogger(AbstractPatientTemplate.class.getName())
                    .info(msg);
            event.rerouteToError(IllegalArgumentException.class, msg);
        }
    }

    protected void loadPatient(Patient aPatient) {
        patient = aPatient;

        getElement().setPropertyBean("patient",
                PatientViewModel.from(patient));
    }

    protected Patient getPatient() {
        return patient;
    }
}
