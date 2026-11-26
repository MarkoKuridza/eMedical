package org.emedical.specifications;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class AppointmentFilter {
    
    private Integer doctorId;
    private Integer nurseId;
    private Integer patientId;
    private Integer teamId;

    private LocalDateTime start;
    private LocalDateTime end;
}
