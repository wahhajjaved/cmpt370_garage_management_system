package Codecs;

import dataStructures.EmployeeData;
import org.bson.BsonReader;
import org.bson.BsonType;
import org.bson.BsonWriter;
import org.bson.codecs.Codec;
import org.bson.codecs.DecoderContext;
import org.bson.codecs.EncoderContext;
import org.bson.codecs.configuration.CodecRegistry;

import java.time.LocalDate;

public class EmployeeDataCodec implements Codec<EmployeeData> {


	@Override
	public EmployeeData decode(BsonReader bsonReader, DecoderContext decoderContext) {
		bsonReader.readStartDocument();

		bsonReader.readObjectId();
		String id = nullToStr( bsonReader.readString("id") );
		String firstName = nullToStr( bsonReader.readString("firstName") );
		String midName = nullToStr( bsonReader.readString("midName") );
		String lastName = nullToStr( bsonReader.readString("lastName") );
		String phone = nullToStr( bsonReader.readString("phone") );
		String email = nullToStr( bsonReader.readString("email") );
		String dob = nullToStr( bsonReader.readString("dob") );
		String sin = nullToStr( bsonReader.readString("sin") );
		String employeeType = nullToStr( bsonReader.readString("employeeType") );

		bsonReader.readEndDocument();
		return new EmployeeData(id, firstName, midName, lastName, phone, email, dob,
				sin, employeeType);
	}

	@Override
	public void encode(BsonWriter bsonWriter, EmployeeData employeeData, EncoderContext encoderContext) {
		bsonWriter.writeStartDocument();
		bsonWriter.writeName("id");
		bsonWriter.writeString(employeeData.getId());
		bsonWriter.writeName("firstName");
		bsonWriter.writeString(employeeData.getFirstName());
		bsonWriter.writeName("midName");
		bsonWriter.writeString(employeeData.getMidName());
		bsonWriter.writeName("lastName");
		bsonWriter.writeString(employeeData.getLastName());
		bsonWriter.writeName("phone");
		bsonWriter.writeString(employeeData.getPhone());
		bsonWriter.writeName("email");
		bsonWriter.writeString(employeeData.getEmail());
		bsonWriter.writeName("dob");
		bsonWriter.writeString(employeeData.getDob().toString());
		bsonWriter.writeName("sin");
		bsonWriter.writeString(employeeData.getSin());
		bsonWriter.writeName("employeeType");
		bsonWriter.writeString(employeeData.getEmployeeType());
		bsonWriter.writeEndDocument();

	}

	@Override
	public Class<EmployeeData> getEncoderClass() {
		return EmployeeData.class;
	}

	private String nullToStr(String s){
		if(s == null)
			return "";
		return s;
	}
}
