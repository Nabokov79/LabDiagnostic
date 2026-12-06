package ru.nabokovsg.laboratorynk.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "measuring_tools")
public class MeasuringTool {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "tool_type")
    private String toolType;
    @Column(name = "name")
    private String name;
    @Column(name = "model")
    private String model;
    @Column(name = "purpose")
    private String purpose;
    @Column(name = "exploitation")
    private LocalDate exploitation;
    @Column(name = "verification_date")
    private LocalDate verificationDate;
    @Column(name = "next_verification_date")
    private LocalDate nextVerificationDate;
    @Column(name = "organization")
    private String organization;
    @Column(name = "certificate_number")
    private String certificateNumber;
    @Column(name = "registry")
    private String registry;
    @Column(name = "note")
    private String note;
    @Column(name = "employee_id")
    private Long employeeId;
    @Column(name = "manufacturer")
    private String manufacturer;
    @Column(name = "manufacturing")
    private LocalDate manufacturing;
    @Column(name = "work_number")
    private String workNumber;
    @Column(name = "minMeasurement_thickness")
    private Float minMeasurementThickness;
    @Column(name = "maxMeasurement_thickness")
    private Float maxMeasurementThickness;
    @Column(name = "measurement_error")
    private Float measurementError;
    @Column(name = "dimensions")
    private String dimensions;
    @Column(name = "temperature_range")
    private String temperatureRange;
    @Column(name = "contact_face_size")
    private String contactFaceSize;
    @Column(name = "size_element")
    private String sizeElement;
    @Column(name = "connector_type")
    private String connectorType;
    @Column(name = "speed_range")
    private String speedRange;
    @Column(name = "material")
    private String material;
    @Column(name = "beam_angle")
    private String beamAngle;
    @Column(name = "probe_index_deviation")
    private Integer probeIndexDeviation;
    @Column(name = "probe_index")
    private Integer probeIndex;
    @Column(name = "measurement_method")
    private String measurementMethod;
    @Column(name = "roughness")
    private String roughness;
    @Column(name = "signal_ratio")
    private Integer signalRatio;
    @Column(name = "frequency_oscillations")
    private Float frequencyOscillations;
    @Column(name = "nominal_frequency")
    private Integer nominalFrequency;
    @Column(name = "signal_duration")
    private Float signalDuration;
    @Column(name = "thickness")
    private Float thickness;
    @Column(name = "diameter")
    private Float diameter;
    @Column(name = "drilling_diameter")
    private Float drillingDiameter;
    @Column(name = "first_height")
    private Float firstHeight;
    @Column(name = "first_width")
    private Float firstWidth;
    @Column(name = "second_height")
    private Float secondHeight;
    @Column(name = "second_width")
    private Float secondWidth;
}