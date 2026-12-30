<div ng-if="port=='CNSHA'">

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
					<th class="text-left" colspan="15">Load</th>
					</tr>
			        <tr>
			        <th></th>
			        <th class="text-center" colspan="2">Stevedore Yangtze T/S same terminal -Basic rate (100%)</th>
			        <th class="text-center" colspan="2">Stevedore Yangtze T/S different terminal (100%)</th>
					<th class="text-center" colspan="2">Stevedore Other domestic and International T/S -MARSALINER cost (100%)</th>
			        <th class="text-center" colspan="2">T/S ISPS (100%)</th>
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
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20A}}</span>            
			         </td>
			  			
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table>
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 530px;">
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
					<th class="text-left" colspan="15"><b>Discharge</b></th>
					</tr>
			        <tr>
			        <th></th>
			        <th class="text-center" colspan="2">Stevedore Yangtze T/S same terminal -Basic rate (100%)</th>
			        <th class="text-center" colspan="2">Stevedore Yangtze T/S different terminal (100%)</th>
					<th class="text-center" colspan="2">Stevedore Other domestic and International T/S -MARSALINER cost (100%)</th>
			        <th class="text-center" colspan="2">T/S ISPS (100%)</th>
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
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20A}}</span>            
			         </td>
			  			
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40R4}}</span>            
			         </td>
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table> 
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 530px;">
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
				
				
				<div ng-if="port=='CNDCB'">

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
					<th class="text-left" colspan="15">Load</th>
					</tr>
			        <tr>
			        <th></th>
			        <!-- <th class="text-center" colspan="2">Stevedorage T/S (100%)</th>
			        <th class="text-center" colspan="2">Stevedorage local cargo (100%)</th> -->
					<th class="text-center" colspan="2">Stevedorage barge (100%)</th>
			       <!--  <th class="text-center" colspan="2">T/S ISPS (100%)</th> -->
					<th></th>
			       </tr>
			       <tr>
			        <th class="width_15 text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<!-- <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th> -->
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20A}}</span>            
			         </td>
			  			
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table>
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 530px;">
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
					<th class="text-left" colspan="15"><b>Discharge</b></th>
					</tr>
			        <tr>
			        <th></th>
			        <!-- <th class="text-center" colspan="2">Stevedorage T/S (100%)</th>
			        <th class="text-center" colspan="2">Stevedorage local cargo (100%)</th> -->
					<th class="text-center" colspan="2">Stevedorage barge (100%)</th>
			        <!-- <th class="text-center" colspan="2">T/S ISPS (100%)</th> -->
					<th></th>
			       </tr>
			       <tr>
			        <th class="width_15 text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<!-- <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th> -->
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20A}}</span>            
			         </td>
			  			
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R1}}</span>            
			         </td>
			  		<!-- <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R2}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table> 
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 530px;">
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
				
				
				
				<div ng-if="port=='CNNGB' || port=='CNSHK'">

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
					<th class="text-left" colspan="15">Load</th>
					</tr>
			        <tr>
			        <th></th>
			        <!-- <th class="text-center" colspan="2">Stevedorage local cargo (100%)</th> -->
			        <!-- <th class="text-center" colspan="2">Import empty lift on charge (100%)</th> -->
					<th class="text-center" colspan="2">Stevedore T/S (100%)</th>
			        <th class="text-center" colspan="2">T/S ISPS (100%)</th>
					<th></th>
			       </tr>
			       <tr>
			        <th class="width_20 text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<!-- <th class="text-center">Count</th>
			        <th class="text-center">Rate</th> -->
					<!-- <th class="text-center">Count</th>
			        <th class="text-center">Rate</th> -->
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m20A}}</span>            
			         </td>
			  			
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.m45R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.d45R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.r40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.oog40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.imco_40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.flexi_40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreLoad.di40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreLoad.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreLoad.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table>     
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 530px;">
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
					<th class="text-left" colspan="15"><b>Discharge</b></th>
					</tr>
			        <tr>
			        <th></th>
			       <!--  <th class="text-center" colspan="2">Stevedorage local cargo (100%)</th> -->
			        <!-- <th class="text-center" colspan="2">Import empty lift on charge (100%)</th> -->
					<th class="text-center" colspan="2">Stevedore T/S (100%)</th>
			        <th class="text-center" colspan="2">T/S ISPS (100%)</th>
					<th></th>
			       </tr>
			       <tr>
			        <th class="width_20 text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<!-- <th class="text-center">Count</th>
			        <th class="text-center">Rate</th> -->
					<!-- <th class="text-center">Count</th>
			        <th class="text-center">Rate</th> -->
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20A}}</span>            
			         </td>
			  			
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20R3}}</span>            
			         </td> -->
			  		<!--  <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40R3}}</span>            
			         </td> -->
			  		 <!-- <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table> 
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 530px;">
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
				
				
				
				
				<div ng-if="port=='CNTAOO'">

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
					<th class="text-left" colspan="15">Load</th>
					</tr>
			        <tr>
			        <th></th>
			        <th class="text-center" colspan="2">Stevedorage local cargo and T/S(VAT 6%) (100%)</th>
			        <th class="text-center" colspan="2">T/S ISPS (100%)</th>
					<th></th>
			       </tr>
			       <tr>
			        <th class="text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center" >          
					    <span class="bold">M20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m20R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m20A}}</span>            
					 </td>
				  			
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">M40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m40R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">M45</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m45C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m45R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m45C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m45R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m45A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">D20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d20R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">D40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d40R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">D45</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d45C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d45R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d45C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d45R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d45A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">R20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r20R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">R40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r40R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold" >OOG20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog20R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">OOG40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog40R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">IMCO 20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_20R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">IMCO 40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_40R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center" >          
					    <span class="bold">FLEXI 20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_20R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center" >          
					    <span class="bold">FLEXI 40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_40R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">DI20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di20R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di20A}}</span>            
					 </td>
				  		
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center" >          
					    <span class="bold" >DI40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di40R2}}</span>            
					 </td>
					
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di40A}}</span>            
					 </td>
			
					</tr>
			
			
			       </tbody>
			 
			    </table>
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 528px;">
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
					<th class="text-left" colspan="15"><b>Discharge</b></th>
					</tr>
			        <tr>
			        <th></th>
			        <th class="text-center" colspan="2">Stevedorage local cargo and T/S(VAT 6%) (100%)</th>
			        <th class="text-center" colspan="2">T/S ISPS (100%)</th>
					<th></th>
			       </tr>
			       <tr>
			        <th class="text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20A}}</span>            
			         </td>
			  			
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R2}}</span>            
			         </td>
			        
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table> 
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 528px;">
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
				
				
				<div ng-if="port=='CNXMN'">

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
					<th class="text-left" colspan="15">Load</th>
					</tr>
			        <tr>
			        <th></th>
			        <!-- <th class="text-center" colspan="2">Stevedorage local cargo (100%)</th> -->
			        <th class="text-center" colspan="2">Stevedore Domestic t/s (100%)</th>
					<th class="text-center" colspan="2">Stevedore International T/S -MARSALINER cost (100%)</th>
			       <!--  <th class="text-center" colspan="2">T/S ISPS (100%)</th> -->
					<th></th>
			       </tr>
			       <tr>
			        <th class="width_15 text-center ">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<!-- <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th> -->
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center" >          
					    <span class="bold">M20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m20R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.m20C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m20R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m20C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m20R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m20A}}</span>            
					 </td>
				  			
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">M40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m40R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.m40C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m40R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m40C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m40R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">M45</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m45C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m45R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m45C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.m45R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.m45C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m45R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m45C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m45R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.m45A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">D20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d20R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.d20C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d20R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d20C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d20R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">D40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d40R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.d40C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d40R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d40C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d40R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">D45</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d45C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d45R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d45C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.d45R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.d45C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d45R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d45C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d45R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.d45A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">R20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r20R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.r20C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r20R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r20C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r20R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">R40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.r40R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.r40C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r40R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r40C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r40R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.r40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold" >OOG20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog20R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.oog20C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog20R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog20C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog20R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">OOG40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.oog40R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.oog40C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog40R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog40C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog40R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.oog40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">IMCO 20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_20R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.imco_20C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_20R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_20C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_20R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">IMCO 40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.imco_40R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.imco_40C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_40R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_40C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_40R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.imco_40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center" >          
					    <span class="bold">FLEXI 20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_20R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.flexi_20C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_20R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_20C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_20R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_20A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center" >          
					    <span class="bold">FLEXI 40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.flexi_40R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.flexi_40C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_40R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_40C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_40R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.flexi_40A}}</span>            
					 </td>
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center"  >          
					    <span class="bold">DI20</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di20C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di20R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di20C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di20R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.di20C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di20R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di20C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di20R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di20A}}</span>            
					 </td>
				  		
			
					</tr>
			
				<tr ng-repeat="stevedoreLoad in additionalChargeLoad">
					 <td align="center" >          
					    <span class="bold" >DI40</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di40C1}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di40R1}}</span>            
					 </td>
				  		<td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di40C2}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right " >
					    <span >{{stevedoreLoad.di40R2}}</span>            
					 </td>
					<!-- <td class="width_6 padding-number-align text-right " >
					    <span>{{stevedoreLoad.di40C3}}</span>            
					 </td>
				  			<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di40R3}}</span>            
					 </td>
				  		 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di40C4}}</span>            
					 </td>
					<td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di40R4}}</span>            
					 </td> -->
					 <td class="width_6 padding-number-align text-right "  >
					    <span>{{stevedoreLoad.di40A}}</span>            
					 </td>
			
					</tr>
			
			
			       </tbody>
			 
			    </table>
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 530px;">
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
					<th class="text-left" colspan="15"><b>Discharge</b></th>
					</tr>
			        <tr>
			        <th></th>
			       <!--  <th class="text-center" colspan="2">Stevedorage local cargo (100%)</th> -->
			        <th class="text-center" colspan="2">Stevedore Domestic t/s (100%)</th>
					<th class="text-center" colspan="2">Stevedore International T/S -MARSALINER cost (100%)</th>
			        <!-- <th class="text-center" colspan="2">T/S ISPS (100%)</th> -->
					<th></th>
			       </tr>
			       <tr>
			        <th class="width_15 text-center">Container Type</th>
			        <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<!-- <th class="text-center">Count</th>
			        <th class="text-center">Rate</th>
					<th class="text-center">Count</th>
			        <th class="text-center">Rate</th> -->
					<th class="text-center">Amount</th>
			       </tr>
			       </thead>
			      
			       <tbody class="tr-tbody" >
			
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">M20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m20R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m20A}}</span>            
			         </td>
			  			
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">M45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.m45R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.m45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.m45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d40R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">D45</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.d45R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.d45C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.d45A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r20R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.r20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">R40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.r40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.r40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.r40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold" >OOG20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog20R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.oog20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">OOG40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.oog40R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.oog40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.oog40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_20R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.imco_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">IMCO 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.imco_40R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.imco_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.imco_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_20R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.flexi_20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_20A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold">FLEXI 40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.flexi_40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.flexi_40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.flexi_40A}}</span>            
			         </td>
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center"  >          
			            <span class="bold">DI20</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di20R2}}</span>            
			         </td>
			       <!--  <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.di20C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di20A}}</span>            
			         </td>
			  		
			
			        </tr>
			
			<tr ng-repeat="stevedoreDischarge in additionalChargeDischarge">
			         <td align="center" >          
			            <span class="bold" >DI40</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C1}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R1}}</span>            
			         </td>
			  		<td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40C2}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right " >
			            <span >{{stevedoreDischarge.di40R2}}</span>            
			         </td>
			        <!-- <td class="width_6 padding-number-align text-right " >
			            <span>{{stevedoreDischarge.di40C3}}</span>            
			         </td>
			  			<td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40R3}}</span>            
			         </td>
			  		 <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40C4}}</span>            
			         </td>
			        <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40R4}}</span>            
			         </td> -->
			         <td class="width_6 padding-number-align text-right "  >
			            <span>{{stevedoreDischarge.di40A}}</span>            
			         </td>
			
			        </tr>
			
			
			       </tbody>
			 
			    </table> 
			<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10" style="margin-left: 530px;">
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