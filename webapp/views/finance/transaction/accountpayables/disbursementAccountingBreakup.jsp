
<div ng-if="lashing">
				
			<div class="modal-header bold"></div>
			<div class="row">
			 <div class="col-lg-12">
			  <div class="col-lg-12">  
			  <div class="table-responsive tr-fixed">
			<div ng-if="">
			
			<span style="color:red;" class="bold">Slot cost details not found!. </span>
			
			</div>
			   <table border=1 cellspacing=0 cellpadding=0
			              bordercolor="#808080"
			              class="table table-striped table-hover dataTable no-footer booksfixed">
			       <thead class="tr-thead dataTables-Main-Head" >
					<tr style="font-size: 25px;">
					<th class="text-left" colspan="22">Load</th>
					</tr>
			        <tr>
			        <th></th>
			        <th class="text-center" colspan="2">NIGHT SERVICE (50%)</th>
			        <th class="text-center" colspan="2">MIDNIGHT OPERATION (24:00-4:00) (100%)</th>
					<th class="text-center" colspan="2">HOLIDAY SERVICE (50%)</th>
			        <th class="text-center" colspan="2">NON OFFICE HOUR SERVICE (50%)</th>
					<th class="text-center" colspan="2">STREAM OPERATION (30%)</th>
			        <th class="text-center" colspan="2">PREMIUM WINTER TIME (DEC,JAN,FEB & MAR) (15%)</th>
					<th class="text-center" colspan="2">DIRTY CARGO OPERATION (50%)</th>
			        <th class="text-center" colspan="2">OPERATION IN RAIN WEATHER (50%)</th>
					<th class="text-center" colspan="2">OPERATION IN HEAT WAVE WARNINGS WEATHER (12:00-15:00) (30%)</th>
					<th class="text-center" colspan="2">OPERATION IN SNOWY WEATHER (50%)</th>
					<th></th>
			       </tr>
			       <tr>
			        <th class="text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			         
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m40R9}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m40R10}}</span>            
			         </td>
			  			
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m45R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m45C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m45R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m45C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m45R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.m45C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m45R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m45C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m45R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m45C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m45R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m45C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.m45R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d40A}}</span>            
			         </td>
			
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d45R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d45C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d45R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d45C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d45R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.d45C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d45R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d45C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d45R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d45C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d45R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d45C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.d45R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.r40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.r40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.oog40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.oog40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_20R9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_20R10}}</span>            
			         </td>	
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.imco_40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.imco_40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.flexi_40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.flexi_40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.flexi_40A}}</span>            
			         </td>
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="lashingLoad in  additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingLoad.di40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingLoad.di40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingLoad.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table>
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 1183px;">
					<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
					<div class="col-md-7 padding-left-0">
						<input type="text" class="form-control input-sm text-right" ng-model="total1" disabled>
					</div>
				</div>
			<br>
			<br>
			
			<table border=1 cellspacing=0 cellpadding=0
			              bordercolor="#808080"
			              class="table table-striped table-hover dataTable no-footer booksfixed">
			       <thead class="tr-thead dataTables-Main-Head" >
					<tr style="font-size: 25px;">
					<th class="text-left" colspan="22"><b>Discharge</b></th>
					</tr>
			        <tr>
			        <th></th>
			        <th class="text-center" colspan="2">NIGHT SERVICE (50%)</th>
			        <th class="text-center" colspan="2">MIDNIGHT OPERATION (24:00-4:00) (100%)</th>
					<th class="text-center" colspan="2">HOLIDAY SERVICE (50%)</th>
			        <th class="text-center" colspan="2">NON OFFICE HOUR SERVICE (50%)</th>
					<th class="text-center" colspan="2">STREAM OPERATION (30%)</th>
			        <th class="text-center" colspan="2">PREMIUM WINTER TIME (DEC,JAN,FEB & MAR) (15%)</th>
					<th class="text-center" colspan="2">DIRTY CARGO OPERATION (50%)</th>
			        <th class="text-center" colspan="2">OPERATION IN RAIN WEATHER (50%)</th>
					<th class="text-center" colspan="2">OPERATION IN HEAT WAVE WARNINGS WEATHER (12:00-15:00) (30%)</th>
					<th class="text-center" colspan="2">OPERATION IN SNOWY WEATHER (50%)</th>
					<th></th>
			       </tr>
			       <tr>
			        <th class="text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			         
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m45R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m45C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m45R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m45C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m45R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.m45C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m45R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m45C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m45R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m45C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m45R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m45C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.m45R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d40A}}</span>            
			         </td>
			
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d45R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d45C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d45R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d45C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d45R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.d45C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d45R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d45C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d45R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d45C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d45R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d45C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.d45R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.r40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.r40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.oog40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.oog40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.imco_40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.imco_40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.flexi_40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.flexi_40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.flexi_40A}}</span>            
			         </td>
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di20C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di20R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="lashingDischarge in  additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{lashingDischarge.di40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di40C10}}</span>            
			         </td>
					<td class="width_6 padding-number-align text-right " >
			            <span>{{lashingDischarge.di40R10}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{lashingDischarge.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table> 
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 1183px;">
					<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
					<div class="col-md-7 padding-left-0">
						<input type="text" class="form-control input-sm text-right" ng-model="total2" disabled>
					</div>
				</div>
			<br>
			   </div> 
			  </div>
			 </div> 
			</div>
			<div class="modal-footer">
			
			 
			 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
			</div>
				
				</div>
				
				
				
				<div ng-if="tally">

			<div class="modal-header bold"></div>
			<div class="row">
			 <div class="col-lg-12">
			  <div class="col-lg-12">  
			  <div class="table-responsive tr-fixed">
			<div ng-if="">
			
			<span style="color:red;" class="bold">Slot cost details not found!. </span>
			
			</div>
			   <table border=1 cellspacing=0 cellpadding=0
			              bordercolor="#808080"
			              class="table table-striped table-hover dataTable no-footer booksfixed">
			       <thead class="tr-thead dataTables-Main-Head" >
					<tr style="font-size: 25px;">
					<th class="text-left" colspan="22">Load</th>
					</tr>
			        <tr>
			        <th></th>
			        <th class="text-center" colspan="2">HALF NIGHT (50%)</th>
			        <th class="text-center" colspan="2">SATURDAY,SUNDAY,HOLIDAY (50%)</th>
					<th class="text-center" colspan="2">MID NIGHT (75%)</th>
			        <th class="text-center" colspan="2">FROZEN (40%)</th>
					<th class="text-center" colspan="2">DIRTY CARGO (30%)</th>
			        <th class="text-center" colspan="2">RAIN (30%)</th>
					<th class="text-center" colspan="2">SNOW (30%)</th>
			        <th class="text-center" colspan="2">STREAM (30%)</th>
					<th class="text-center" colspan="2">WINTER (1ST DEC - END OF FEB) (15%)</th>
					<th></th>
			       </tr>
			       <tr>
			        <th class="text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{tallyLoad.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{tallyLoad.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{tallyLoad.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{tallyLoad.m20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{tallyLoad.m20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{tallyLoad.m20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m45R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m45R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m45R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.m45C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d45R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d45R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d45R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.d45C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20R9}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.r40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.oog40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.imco_40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.flexi_40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="tallyLoad in  additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyLoad.di40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyLoad.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table>
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 1135px;">
					<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
					<div class="col-md-7 padding-left-0">
						<input type="text" align="right" class="form-control input-sm text-right" ng-model="total1" disabled>
					</div>
				</div>
			<br>
			<br>
			
			<table border=1 cellspacing=0 cellpadding=0
			              bordercolor="#808080"
			              class="table table-striped table-hover dataTable no-footer booksfixed">
			       <thead class="tr-thead dataTables-Main-Head" >
					<tr style="font-size: 25px;">
					<th class="text-left" colspan="22"><b>Discharge</b></th>
					</tr>
			        <tr>
			        <th></th>
			        <th class="text-center" colspan="2">HALF NIGHT (50%)</th>
			        <th class="text-center" colspan="2">SATURDAY,SUNDAY,HOLIDAY (50%)</th>
					<th class="text-center" colspan="2">MID NIGHT (75%)</th>
			        <th class="text-center" colspan="2">FROZEN (40%)</th>
					<th class="text-center" colspan="2">DIRTY CARGO (30%)</th>
			        <th class="text-center" colspan="2">RAIN (30%)</th>
					<th class="text-center" colspan="2">SNOW (30%)</th>
			        <th class="text-center" colspan="2">STREAM (30%)</th>
					<th class="text-center" colspan="2">WINTER (1ST DEC - END OF FEB) (15%)</th>
					<th></th>
			       </tr>
			       <tr>
			        <th class="text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{tallyDischarge.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{tallyDischarge.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{tallyDischarge.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{tallyDischarge.m20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{tallyDischarge.m20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span >{{tallyDischarge.m20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m45R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m45R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m45R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.m45C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d45R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d45R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d45R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.d45C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20R9}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.r40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.oog40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.imco_40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.flexi_40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di20R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di20R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di20R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di20C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="tallyDischarge in  additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di40R4}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40C5}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di40R5}}</span>            
			         </td>
			
					<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40C6}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di40R6}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{tallyDischarge.di40C7}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40R7}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40C8}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40R8}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40C9}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40R9}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right " >
			            <span>{{tallyDischarge.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table> 
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 1135px;">
					<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
					<div class="col-md-7 padding-left-0">
						<input type="text" class="form-control input-sm text-right" ng-model="total2" disabled>
					</div>
				</div>
			<br>
			   </div> 
			  </div>
			 </div> 
			</div>
			<div class="modal-footer">
			
			 
			 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
			</div>
				
				</div>
				
				
				
				