
<style>
.ngdialog-content{
	width:928px !important; 
}
.ngdialog-close{
 margin-right: -7%;
 }
</style>
<div class="padding-0" style="width: 113%; margin-left: -6%;">
	<div class="panel panel-default padding-0">
		<div align="center" class="panel-heading pnl-hding font-bold"
			style="color: white">Driver - Trip Details</div>
		  
		<div class="panel-body" ng-if="drView.isTruck">
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list">
							<div class="panel panel-default" style="width: 100%">

								<div class="panel-body" >
								<table 
							class="table table-striped table-bordered table-hover dataTable no-footer"
							role="grid" aria-describedby="dt_basic_info">
							<thead class="dataTables-Main-Head">
								<tr class="customHead">
									<th class="width_6">Driver Name</th>
									<th class="width_6">From Location</th>
									<th class="width_6">To Location</th>
									<th class="width_7">ETD</th>
									<th class="width_7">ETA</th>
								</tr>
							</thead>
							<tbody>
								<tr >
									<td class="width_6">{{drView.driverName}}</td>
									<td class="width_6">{{drView.fromLoc}}</td>
									<td class="width_6">{{drView.toLoc}}</td>
									<td class="width_7">{{drView.start}}</td>
									<td class="width_7">{{drView.end}}</td>
									
								</tr>
							</tbody>
						</table>
								</div>
								<br />
							</div>
						</div>
					</div>


				</div>
			</div>

		</div> 

	</div>
</div>