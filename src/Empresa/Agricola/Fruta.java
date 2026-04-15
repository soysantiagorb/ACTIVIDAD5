package Empresa.Agricola;

import java.util.ArrayList;
import java.util.Objects;

public class Fruta implements Comparable<Fruta>{

        private String NombreFruta;
        private double Hectareas;
        private double CostoProduccionTon;
        private double PrecioVentaTon;
        private ArrayList<PeriodoCosecha> Periodos;

        public Fruta(String nombreFruta, double hectareas, double costoProduccionTon, ArrayList<PeriodoCosecha> periodos, double precioVentaTon) {
            this.NombreFruta = nombreFruta;
            this.Hectareas = hectareas;
            this.CostoProduccionTon = costoProduccionTon;
            this.Periodos = periodos;
            this.PrecioVentaTon = precioVentaTon;
        }

        public String getNombreFruta() {
            return NombreFruta;
        }

        public void setNombreFruta(String nombreFruta) {
            NombreFruta = nombreFruta;
        }

        public double getHectareas() {
            return Hectareas;
        }

        public void setHectareas(double hectareas) {
            Hectareas = hectareas;
        }

        public double getCostoProduccionTon() {
            return CostoProduccionTon;
        }

        public void setCostoProduccionTon(double costoProduccionTon) {
            CostoProduccionTon = costoProduccionTon;
        }

        public double getPrecioVentaTon() {
            return PrecioVentaTon;
        }

        public void setPrecioVentaTon(double precioVentaTon) {
            PrecioVentaTon = precioVentaTon;
        }

        public ArrayList<PeriodoCosecha> getPeriodos() {
            return Periodos;
        }

        public void agregarPeriodo(PeriodoCosecha periodo) {
            Periodos.add(periodo);
        }

        public void eliminarPeriodo(PeriodoCosecha periodo) {
            Periodos.remove(periodo);
        }

        public double gananciaPeriodo(PeriodoCosecha p) {
            return p.gananciaTotal(Hectareas, CostoProduccionTon, PrecioVentaTon);
        }

        @Override
        public int compareTo(Fruta f) {
            return this.NombreFruta.compareTo(f.NombreFruta);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Fruta)) return false;
            Fruta f = (Fruta) obj;
            return NombreFruta.equals(f.NombreFruta);
        }

        @Override
        public int hashCode() {
            return Objects.hash(NombreFruta);
        }

        @Override
        public String toString() {
            return "Fruta: " + NombreFruta +
                    "\nHectareas: " + Hectareas +
                    "\nCosto Produccion Ton: " + CostoProduccionTon +
                    "\nPrecio Venta Ton: " + PrecioVentaTon;
        }
    }

