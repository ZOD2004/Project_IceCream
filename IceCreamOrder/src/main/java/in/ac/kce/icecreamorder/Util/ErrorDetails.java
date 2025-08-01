package in.ac.kce.icecreamorder.Util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorDetails{
    String desc;
    String message;
    Date timeStamp;
}
