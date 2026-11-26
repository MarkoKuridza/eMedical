package org.emedical.specifications;

import java.time.LocalDateTime;

import org.emedical.models.entities.AppointmentEntity;
import org.springframework.data.jpa.domain.Specification;

public class AppointmentSpecification {
    
    public static Specification<AppointmentEntity> hasDoctorId(Integer doctorId) {
        return (root, query, cb) -> {

            if(doctorId == null) {
                return cb.conjunction();
            }

            return  cb.equal(root.get("doctor").get("id"), doctorId);
        };
    }

    public static Specification<AppointmentEntity> hasNurseId(Integer nurseId) {
        return (root, query, cb) -> {

            if(nurseId == null) {
                return cb.conjunction();
            }

            return  cb.equal(root.get("nurse").get("id"), nurseId);
        };
    }

    public static Specification<AppointmentEntity> hasPatientId(Integer patientId) {
        return (root, query, cb) -> {

            if(patientId == null) {
                return cb.conjunction();
            }

            return  cb.equal(root.get("patient").get("id"), patientId);
        };
    }

    public static Specification<AppointmentEntity> hasTeamId(Integer teamId) {
        return (root, query, cb) -> {

            if(teamId == null) {
                return cb.conjunction();
            }

            return  cb.equal(root.get("team").get("id"), teamId);
        };
    }

    public static Specification<AppointmentEntity> betweenDates(LocalDateTime start, LocalDateTime end) {
        return  (root, query, cb) -> cb.between(root.get("appointmentDate"), start, end);
    }
}
