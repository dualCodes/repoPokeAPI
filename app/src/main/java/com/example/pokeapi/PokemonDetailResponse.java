package com.example.pokeapi;

import java.util.List;

public class PokemonDetailResponse {
    public int id;
    public String name;
    public Sprites sprites;
    public List<Stat> stats;
    public List<TypeSlot> types;

    public static class Sprites {
        public String front_default;
    }

    public static class Stat {
        public int base_stat;
        public StatInfo stat;

        public static class StatInfo {
            public String name;
        }
    }

    public static class TypeSlot {
        public TypeInfo type;

        public static class TypeInfo {
            public String name;
        }
    }
}