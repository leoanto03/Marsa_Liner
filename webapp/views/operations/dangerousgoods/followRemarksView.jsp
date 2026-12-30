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
	max-width: 40%;
	width: 40%;
	position: absolute;
	top: 20%;
	left: 28%;
	margin: 0 auto;
}
</style>
<div class="panel panel-default panel-default-form">
<div class="wrapper-md">
 	<div class="panel-body float-left padding-0">
		<form name="dgStatsPopup" class="form-horizontal"
			novalidate>
			<div class="row">
			
			<div class="col-md-5 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" style="font-size: 13px;">
				<h4 class=" text-center" style=" font-size: 15px; " ><b>DG TICKET ID </b>: {{dgTkt}}</h4>
  </div>
   			<span style=" margin-left: 71px; margin-top: 3px;   "> <button class="btn btn-danger" type="button"
										ng-click="popupCancel()">Close</button>
								</span>
								
				 
				 
				
				<div class="col-sm-12">
					<div class="table-responsive clear tab1 ">
						<table class="table table-striped b-t b-light HeaderFreeze">
							<thead>
								<tr>

									<th colspan=1 class="width_25  text-center" style=" font-size: 15px; " >Follow-up By </th>
									<th colspan=1 class="width_25  text-center" style=" font-size: 15px; " >Follow-up Date </th>
									<th colspan=1 class="width_20  text-center" style=" font-size: 15px; " >Follow-Remarks </th>
									  
 								</tr>
							</thead>
							<tbody>
				 <tr ng-repeat="(trIndex, objDistanceItem) in  followDetails ">
 
                         <td>{{objDistanceItem.follow_by}}</td>
                         <td>{{objDistanceItem.follow_date}}</td>
                         <td>{{objDistanceItem.follow_remarks}}</td>
          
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