<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 100px;
}

.ngdialog-content {
	width: 70% !important;
	bottom: 40px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
	
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="ratequotationForm" novalidate>
			<div class="modal-header" style="background-color:#F9F9F9;"> <b>Booking Details</b> </div>
		<div class="row">
			<div class="col-lg-12">
				<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer" >
					<thead class="dataTables-Main-Head">
						<tr>
							
							<th class="width_8" >RR No</th>
							<th class="width_8" >Customer</th>
 							<th class="width_8"  >Booking No</th>
							<th class="width_8"  >Booking Date</th>							 
 							<th class="width_8"  >Booking ConType</th>
							<th class="width_8"  >Booking Quantity</th>
 							<th class="width_8"  >OnBoard ConType</th>
							<th class="width_8"  >OnBoard Quantity</th>

						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="collection in bookingDtls">
						 
						 <td class="sorting"  >{{collection.quotation}}</td>
						 <td class="sorting"  >{{collection.customer}}</td>

							<td class="sorting"  >
	<a ng-click="editBooking(collection.bookingNo)"> <span
									tooltip="{{collection.bookingNo}}"
									class="tool-tip-span font-blue">
						{{collection.bookingNo}}</span></a></td>
							<td class="sorting"  >{{collection.bookingDate}}</td>
							<td class="sorting"  >{{collection.conType}}</td>
							<td class="sorting"  >{{collection.quantityD20}}</td>
							<td class="sorting"  >{{collection.containerType}}</td>
							<td class="sorting"  >{{collection.quantityD40}}</td>
							 
						</tr>
					</tbody>
				</table>
			</div>
			</div> 
		</div>
		<div class="modal-footer" style="background-color:#F9F9F9;">
			<div style="margin-right:45%">
			 
			<button class="btn btn-danger" ng-click="genCancel()"><i class="fa fa-close"></i> Cancel</button></div>
		</div>
<br>

			
		</form>

	</div>
</div>

