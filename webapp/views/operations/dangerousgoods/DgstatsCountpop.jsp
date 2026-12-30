<style>
.ngdialog-overlay {
	
}

.HeaderFreeze>thead {
     position: sticky;
     z-index: 20;
    top: 0px;
    left: 0px;
 
}


.ngdialog {
	z-index: 1000;
}

.inactive {
	color: red !important;
}

.tab1 {

max-height : 600px;

}
 
.clear {
    display: block;
   overflow: auto; 
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 95%;
	width: 95%;
	position: absolute;
	top: 20%;
	left: 2%;
	margin: 0 auto;
}
</style>
<div class="panel panel-default panel-default-form">
<div class="wrapper-md">
 	<div class="panel-body float-left padding-0">
		<form name="dgStatsPopup" class="form-horizontal"
			novalidate>
			<div class="row">
			
			<div ng-if = "dgstatus != 'autoClose'" class="col-md-5 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" style="font-size: 18px;">
			
				<h4 ng-if = "dgstatus != 'Exceed'" class=" text-center" style=" font-size: 15px; " ><b>Status</b> {{dgstatus}} : {{dgcount}}</h4>
				
				<h4 ng-if = "dgstatus == 'Exceed'"  class=" text-center" style=" font-size: 15px; " ><b>24 hrs </b> {{dgstatus}} : {{dgcount}}</h4>
  </div>
  
  
  
			<div ng-if = "dgstatus == 'autoClose'" class="col-md-5 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" style="font-size: 18px;">
			
				<h4   class=" text-center" style=" font-size: 15px; " ><b>Exceeded 14 days no customer reply (Ticket Auto-Closed)</b>  : {{dgcount}}</h4>
				
   </div>
  
  <span>
									<button id="exportXl"  class="btn btn-success btn-m" type="button"
										ng-click="exportExcel()">Detailed Excel</button>
										
										  	<a id="excelExportDG" style="display:none" 
									           	ng-href={{dgtktCnt.filePath}} 
									           	download={{dgtktCnt.fileName}}></a>	
									           	
								</span>
								
								
								<span>
									<button class="btn btn-danger" type="button"
										ng-click="popupCancel()">Close</button>
								</span>
								
				<div class="col-sm-12" ng-if="dgstatus == 'Opened'">
					<div class="table-responsive clear tab1 ">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_25  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_25  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_20  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_20  text-center" style=" font-size: 15px; " >Received Date 
									</th>
                                     <th colspan=1 class="width_25  text-center" style=" font-size: 15px; " > {{dgstatus}} status By  
									</th>
 									<th colspan=1 class="width_25  text-center" style=" font-size: 15px; " >  {{dgstatus}} status Date 
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		   <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
            <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
         <!-- 
              <td>{{objDistanceItem.follow_by}}</td>
             <td>{{objDistanceItem.follow_date}}</td>
             <td>{{objDistanceItem.follow_remarks}}</td>
             
             
              <td>{{objDistanceItem.approved_by}}</td>
             <td>{{objDistanceItem.approved_date}}</td>
             <td>{{objDistanceItem.approved_remarks}}</td>
             
             
              <td>{{objDistanceItem.rejected_by}}</td>
             <td>{{objDistanceItem.rejected_date}}</td>
             <td>{{objDistanceItem.rejected_remarks}}</td> -->
 
								</tr>

							</tbody>
						</table>

                 <footer class="panel-footer" style="padding: 0px;">
					 
					</footer>

						 

					</div>
				</div>
				
				
				<div class="col-sm-12" ng-if="dgstatus == 'Approved'">
					<div class="table-responsive clear tab1">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >Received Date 
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " > Opened By
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >Opened Date
									</th>
                                     <th colspan=1 class="width_10  text-center" style=" font-size: 15px; " > {{dgstatus}} status By  
									</th>
 									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >  {{dgstatus}} status Date 
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >  {{dgstatus}} Remarks
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >  TAT
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		   <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
            <td>{{objDistanceItem.approved_by}}</td>
             <td>{{objDistanceItem.approved_date}}</td>
             <td>{{objDistanceItem.approved_remarks}}</td>
                <td>{{objDistanceItem.tat}}</td>
         <!-- 
              <td>{{objDistanceItem.follow_by}}</td>
             <td>{{objDistanceItem.follow_date}}</td>
             <td>{{objDistanceItem.follow_remarks}}</td>
             
             
              <td>{{objDistanceItem.approved_by}}</td>
             <td>{{objDistanceItem.approved_date}}</td>
             <td>{{objDistanceItem.approved_remarks}}</td>
             
             
              <td>{{objDistanceItem.rejected_by}}</td>
             <td>{{objDistanceItem.rejected_date}}</td>
             <td>{{objDistanceItem.rejected_remarks}}</td> -->
 
								</tr>

							</tbody>
						</table>

                      <footer class="panel-footer" style="padding: 0px;">
 					</footer>
					</div>
				</div>
				
				
				<div class="col-sm-12" ng-if="dgstatus == 'Rejected'">
					<div class="table-responsive clear tab1">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >Received Date 
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " > Opened By
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >Opened Date
									</th>
                                     <th colspan=1 class="width_10  text-center" style=" font-size: 15px; " > {{dgstatus}} status By  
									</th>
 									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >  {{dgstatus}} status Date 
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >  {{dgstatus}} Remarks
									</th>
									<th colspan=1 class="width_10  text-center" style=" font-size: 15px; " >  TAT
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		   <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
             <td>{{objDistanceItem.rejected_by}}</td>
             <td>{{objDistanceItem.rejected_date}}</td>
             <td>{{objDistanceItem.rejected_remarks}}</td> 
                <td>{{objDistanceItem.tat}}</td>
         
 
								</tr>

							</tbody>
						</table>

                      <footer class="panel-footer" style="padding: 0px;">
						 
					</footer>
					</div>
				</div>
				
				
				<div class="col-sm-12" ng-if="dgstatus == 'Pending'">
					<div class="table-responsive clear tab1 ">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_25  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_25  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_20  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_20  text-center" style=" font-size: 15px; " >Received Date 
									</th>
									<th colspan=1 class="width_20  text-center" style=" font-size: 15px; " >TAT
									</th>
 								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		   <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.tat}}</td>
             		</tr>

							</tbody>
						</table>

                 <footer class="panel-footer" style="padding: 0px;">
					 
					</footer>

						 

					</div>
				</div>
				
				
				<div class="col-sm-12" ng-if="dgstatus == 'Follow'">
					<div class="table-responsive clear tab1">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_10 text-center" style=" font-size: 15px; ">DG TKT ID </th>
									<th colspan=1 class="width_10 text-center" style=" font-size: 15px; ">Mail Subject </th>
									<th colspan=1 class="width_10 text-center" style=" font-size: 15px; ">Received From 
									</th>
									<th colspan=1 class="width_10 text-center" style=" font-size: 15px; ">Received Date 
									</th>
									<th colspan=1 class="width_10 text-center" style=" font-size: 15px; "> Opened By
									</th>
									<th colspan=1 class="width_10 text-center" style=" font-size: 15px; ">Opened Date
									</th>
                                     <th colspan=1 class="width_10 text-center" style=" font-size: 15px; "> {{dgstatus}} status By  
									</th>
 									<th colspan=1 class="width_10 text-center"style=" font-size: 15px; ">  {{dgstatus}} status Date 
									</th>
									<th colspan=1 class="width_10 text-center" style=" font-size: 15px; ">  {{dgstatus}} Remarks
									</th>
									<th colspan=1 class="width_10 text-center" style=" font-size: 15px; ">  TAT
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		   <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
             <td>{{objDistanceItem.follow_by}}</td>
             <td>{{objDistanceItem.follow_date}}</td>
             <td>{{objDistanceItem.follow_remarks}}</td>
                 <td>{{objDistanceItem.tat}}</td>
  
								</tr>

							</tbody>
						</table>

                      <footer class="panel-footer" style="padding: 0px;">
 					</footer>
					</div>
				</div>
				
				
				<div class="col-sm-12" ng-if="dgstatus == 'ALL'">
					<div class="table-responsive clear tab1">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received Date 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Opened By
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Opened Date
									</th>
									
									 <th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Follow-up  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Follow-up On 
									</th>
								 
                                     <th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Approved  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Approved status Date 
									</th>
									 
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Rejected  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Rejected status Date 
									</th>
									
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; ">Pending Owners Approval By</th>
								<th colspan=1 class="width_5  text-center" style=" font-size: 15px; ">Pending Owners Approval On</th>

								<th colspan=1 class="width_5  text-center" style=" font-size: 15px; ">Owners Approval By</th>
								<th colspan=1 class="width_5  text-center" style=" font-size: 15px; ">Owners Approval On</th>
									 
									
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  TAT
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		  <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
        
              <td>{{objDistanceItem.follow_by}}</td>
             <td>{{objDistanceItem.follow_date}}</td>
              
             
              <td>{{objDistanceItem.approved_by}}</td>
             <td>{{objDistanceItem.approved_date}}</td>
              
             
              <td>{{objDistanceItem.rejected_by}}</td>
             <td>{{objDistanceItem.rejected_date}}</td>
             
             <td>{{objDistanceItem.poaby}}</td>
								<td>{{objDistanceItem.poadt}}</td>
								
								<td>{{objDistanceItem.oarby}}</td>
								<td>{{objDistanceItem.oardt}}</td>
								
                  <td>{{objDistanceItem.tat}}</td>
   
								</tr>

							</tbody>
						</table>

                      <footer class="panel-footer" style="padding: 0px;">
 					</footer>
					</div>
				</div>
				
				
				<div class="col-sm-12" ng-if="dgstatus == 'Pending Approval'">
					<div class="table-responsive clear tab1">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received Date 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Opened By
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Opened Date
									</th>
									
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; ">Pending Owners Approval By</th>
								<th colspan=1 class="width_5  text-center" style=" font-size: 15px; ">Pending Owners Approval On</th>
									 
									
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  TAT
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		  <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
             
             <td>{{objDistanceItem.poaby}}</td>
								<td>{{objDistanceItem.poadt}}</td>
								
                  <td>{{objDistanceItem.tat}}</td>
   
								</tr>

							</tbody>
						</table>

                      <footer class="panel-footer" style="padding: 0px;">
 					</footer>
					</div>
				</div>
				
				<div class="col-sm-12" ng-if="dgstatus == 'Approval Received'">
					<div class="table-responsive clear tab1">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received Date 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Opened By
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Opened Date
									</th>
									
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; ">Owner's Approved By</th>
								<th colspan=1 class="width_5  text-center" style=" font-size: 15px; ">Owner's Approved On</th>
									 
									
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  TAT
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		  <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
             
             <td>{{objDistanceItem.oarby}}</td>
								<td>{{objDistanceItem.oardt}}</td>
								
                  <td>{{objDistanceItem.tat}}</td>
   
								</tr>

							</tbody>
						</table>

                      <footer class="panel-footer" style="padding: 0px;">
 					</footer>
					</div>
				</div>
				
				
				
				<div class="col-sm-12" ng-if="dgstatus == 'Exceed'">
					<div class="table-responsive clear tab1">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received Date 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Status
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Opened By
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Opened Date
									</th>
									
									 <th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Follow-up  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Follow-up On 
									</th>
								 
                                     <th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Approved  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Approved status Date 
									</th>
									 
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Rejected  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Rejected status Date 
									</th>
									 
									
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  TAT
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		  <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.status}}</td>
           <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
        
              <td>{{objDistanceItem.follow_by}}</td>
             <td>{{objDistanceItem.follow_date}}</td>
              
             
              <td>{{objDistanceItem.approved_by}}</td>
             <td>{{objDistanceItem.approved_date}}</td>
              
             
              <td>{{objDistanceItem.rejected_by}}</td>
             <td>{{objDistanceItem.rejected_date}}</td>
                  <td>{{objDistanceItem.tat}}</td>
   
								</tr>

							</tbody>
						</table>

                      <footer class="panel-footer" style="padding: 0px;">
 					</footer>
					</div>
				</div>
				
				
				
				<div class="col-sm-12" ng-if="dgstatus == 'autoClose'">
					<div class="table-responsive clear tab1">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >DG TKT ID </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Mail Subject </th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received From 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Received Date 
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Status
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Opened By
									</th>
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >Opened Date
									</th>
									
									 <th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Follow-up  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Follow-up On 
									</th>
								 
                                     <th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Approved  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Approved status Date 
									</th>
									 
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " > Rejected  By  
									</th>
 									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  Rejected status Date 
									</th>
									 
									
									<th colspan=1 class="width_5  text-center" style=" font-size: 15px; " >  TAT
									</th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, objDistanceItem) in  dgCountist ">
 
		  <td   >{{objDistanceItem.dgTktNo}}  </td>
          <td   >{{objDistanceItem.subject}}  </td>
          <td>{{objDistanceItem.fromMailId}}</td>
          <td>{{objDistanceItem.receivedDate}}</td>
           <td>{{objDistanceItem.status}}</td>
           <td>{{objDistanceItem.openBy}}</td>
            <td>{{objDistanceItem.openDt}}</td>
        
              <td>{{objDistanceItem.follow_by}}</td>
             <td>{{objDistanceItem.follow_date}}</td>
              
             
              <td>{{objDistanceItem.approved_by}}</td>
             <td>{{objDistanceItem.approved_date}}</td>
              
             
              <td>{{objDistanceItem.rejected_by}}</td>
             <td>{{objDistanceItem.rejected_date}}</td>
                  <td>{{objDistanceItem.tat}}</td>
   
								</tr>

							</tbody>
						</table>

                      <footer class="panel-footer" style="padding: 0px;">
 					</footer>
					</div>
				</div>
				
				
			</div>

		</form>
		<div class="row">
			<br>
		</div>
	</div>
	<footer class="panel-footer"> </footer>
</div>
</div>