package edu.course.lab02;

public class DataSample {
    private final String id;
    private final String label;
    private SampleStatus status;
    private final double[] features;

    public DataSample(String id, String label,
                      SampleStatus status, double[] features) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Invalid id");
        }

        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("Invalid label");
        }

        if (status == null) {
            throw new IllegalArgumentException("Invalid status");
        }

        if (features == null || features.length == 0) {
            throw new IllegalArgumentException("Invalid features");
        }

        for (double feature : features) {
            if (!Double.isFinite(feature)) {
                throw new IllegalArgumentException("Invalid feature value");
            }
        }

        this.id = id;
        this.label = label;
        this.status = status;
        this.features = features.clone();
    }

    public void changeStatus(SampleStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Invalid status");
        }
        this.status = status;
    }

    public boolean isReady() {
        return status == SampleStatus.READY;
    }

    public double averageFeatures() {
        double sum = 0;

        for (double feature : features) {
            sum += feature / features.length;
        }

        return sum;
    }

    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public SampleStatus getStatus() {
        return status;
    }

    public double[] getFeatures() {
        return features.clone();
    }
    public DataSample normalize() {
        double min = features[0];
        double max = features[0];

        for (double feature : features) {
            if (feature < min) {
                min = feature;
            }
            if (feature > max) {
                max = feature;
            }
        }

        double[] normalized = new double[features.length];

        if (max != min) {
            for (int i = 0; i < features.length; i++) {
                normalized[i] = (features[i] / 2 - min / 2)
                        / (max / 2 - min / 2);
            }
        }

        return new DataSample(id, label, status, normalized);
    }
}