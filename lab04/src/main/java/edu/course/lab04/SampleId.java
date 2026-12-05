package edu.course.lab04;

import java.util.Objects;

public final class SampleId {
    private final String datasetName;
    private final int number;

    public SampleId(String datasetName, int number) {
        this.datasetName = datasetName;
        this.number = number;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof SampleId)) {
            return false;
        }

        SampleId other = (SampleId) obj;

        return number == other.number
                && Objects.equals(datasetName, other.datasetName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datasetName, number);
    }

    @Override
    public String toString() {
        return datasetName + ":" + number;
    }
}