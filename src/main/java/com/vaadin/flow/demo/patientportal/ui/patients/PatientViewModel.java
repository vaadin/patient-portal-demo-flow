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

import com.vaadin.demo.entities.Doctor;
import com.vaadin.demo.entities.Patient;
import com.vaadin.flow.demo.patientportal.converters.DateToStringEncoder;
import com.vaadin.flow.demo.patientportal.converters.GenderToStringEncoder;
import com.vaadin.flow.demo.patientportal.converters.LongToStringEncoder;

/**
 * Client-side representation of a {@link Patient}, sent to the patient
 * templates as the {@code patient} property.
 *
 * @author Vaadin Ltd
 */
public record PatientViewModel(String id, String firstName, String middleName,
        String lastName, String gender, String birthDate, String ssn,
        String medicalRecord, String lastVisit, String pictureUrl,
        DoctorName doctor) {

    /**
     * The doctor's name as shown in the patient templates.
     */
    public record DoctorName(String firstName, String lastName) {

        static DoctorName from(Doctor doctor) {
            return doctor == null ? null
                    : new DoctorName(doctor.getFirstName(),
                            doctor.getLastName());
        }
    }

    public static PatientViewModel from(Patient patient) {
        return new PatientViewModel(LongToStringEncoder.encode(patient.getId()),
                patient.getFirstName(), patient.getMiddleName(),
                patient.getLastName(),
                GenderToStringEncoder.encode(patient.getGender()),
                DateToStringEncoder.encode(patient.getBirthDate()),
                patient.getSsn(),
                LongToStringEncoder.encode(patient.getMedicalRecord()),
                DateToStringEncoder.encode(patient.getLastVisit()),
                patient.getPictureUrl(),
                DoctorName.from(patient.getDoctor()));
    }
}
