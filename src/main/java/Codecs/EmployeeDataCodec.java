package Codecs;

import dataStructures.EmployeeData;
import org.bson.BsonReader;
import org.bson.BsonType;
import org.bson.BsonWriter;
import org.bson.codecs.Codec;
import org.bson.codecs.DecoderContext;
import org.bson.codecs.EncoderContext;

import java.time.LocalDate;

public class EmployeeDataCodec implements Codec<EmployeeData> {
	@Override
	public EmployeeData decode(BsonReader bsonReader, DecoderContext decoderContext) {
		String id;
		String firstName;
		String midName;
		String lastName;
		String phone;
		String email;
		String dob;
		String sin;
		String employeeType;

		bsonReader.readStartDocument();
		id = nullToStr( bsonReader.readString("id") );
		firstName = nullToStr( bsonReader.readString("firstName") );
		midName = nullToStr( bsonReader.readString("midName") );
		lastName = nullToStr( bsonReader.readString("lastName") );
		phone = nullToStr( bsonReader.readString("phone") );
		email = nullToStr( bsonReader.readString("email") );
		dob = nullToStr( bsonReader.readString("dob") );
		sin = nullToStr( bsonReader.readString("sin") );
		employeeType = nullToStr( bsonReader.readString("employeeType") );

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
