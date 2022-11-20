package Codecs;

import dataStructures.EmployeeData;
import org.bson.codecs.Codec;
import org.bson.codecs.configuration.CodecProvider;
import org.bson.codecs.configuration.CodecRegistry;

public class DatabaseCodecProvider implements CodecProvider {
	@Override
	public <T> Codec<T> get(Class<T> aClass, CodecRegistry codecRegistry) {
		if(aClass == EmployeeData.class){
			return (Codec<T>) new EmployeeDataCodec();
		}
		else if (aClass == Shiftv2Codec.class){
			return (Codec<T>) new Shiftv2Codec();
		}

		return null;
	}
}
