package Codecs;

import dataStructures.Shiftv2;
import org.bson.BsonReader;
import org.bson.BsonType;
import org.bson.BsonWriter;
import org.bson.codecs.Codec;
import org.bson.codecs.DecoderContext;
import org.bson.codecs.EncoderContext;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Shiftv2Codec implements Codec<Shiftv2> {
	@Override
	public Shiftv2 decode(BsonReader bsonReader, DecoderContext decoderContext) {
		bsonReader.readStartDocument();

		bsonReader.readObjectId();
		bsonReader.readString("date");
		String id = nullToStr(bsonReader.readString("id"));
		String startTime = nullToStr(bsonReader.readString("startTime"));
		String endTime = nullToStr(bsonReader.readString("endTime"));

		List<String> punches = new ArrayList<>();
		bsonReader.readName("punches");
		bsonReader.readStartArray();
		while(bsonReader.readBsonType() != BsonType.END_OF_DOCUMENT){
			punches.add(nullToStr(bsonReader.readString()));
		}
		bsonReader.readEndArray();

		bsonReader.readEndDocument();
		return new Shiftv2(id, startTime, endTime, punches);
	}

	@Override
	public void encode(BsonWriter bsonWriter, Shiftv2 shiftv2, EncoderContext encoderContext) {
		bsonWriter.writeStartDocument();

		bsonWriter.writeName("date");
		bsonWriter.writeString(shiftv2.getStartTime().toLocalDate().toString());

		bsonWriter.writeName("id");
		bsonWriter.writeString(shiftv2.getId());

		bsonWriter.writeName("startTime");
		bsonWriter.writeString(shiftv2.getStartTime().toString());

		bsonWriter.writeName("endTime");
		bsonWriter.writeString(shiftv2.getEndTime().toString());

		bsonWriter.writeName("punches");
		bsonWriter.writeStartArray();
		for(LocalDateTime punch : shiftv2.getPunches()){
			bsonWriter.writeString(punch.toString());
		}
		bsonWriter.writeEndArray();

		bsonWriter.writeEndDocument();

	}

	@Override
	public Class<Shiftv2> getEncoderClass() {
		return Shiftv2.class;
	}

	private String nullToStr(String s){
		if(s == null)
			return "";
		return s;
	}
}
