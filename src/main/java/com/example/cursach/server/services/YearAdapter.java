package com.example.cursach.server.services;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;
import java.lang.reflect.Type;
import java.time.Year;

public class YearAdapter extends TypeAdapter<Year> {
    @Override
    public void write(JsonWriter out, Year value) throws IOException {
        out.value(value.toString());
    }

    @Override
    public Year read(JsonReader in) throws IOException {
        return Year.parse(in.nextString());
    }
}

