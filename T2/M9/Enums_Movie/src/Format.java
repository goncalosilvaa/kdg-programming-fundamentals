public enum Format {
    VHS,
    DVD,
    BLU_RAY;

    @Override
    public String toString() {
        return String.format("%s", this.name());
    }
}
