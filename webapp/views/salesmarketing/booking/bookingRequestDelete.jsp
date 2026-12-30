<style>
.ngdialog-content{
width: 76% !important;
  bottom: 160px !important;
  margin: 0 auto !important;
}
#container {
    height:50;
    width:100%;
}
.booking-request-video-player {
    width: 100%;
    height: 480px;
    margin: 0 auto;
}

.padding-number-align 
{
padding: 1px 3px !important;
}

.disable_select{
	  pointer-events: none;
}
.disable_select .selectivity-single-select-input{    
background: none;

}
.htDimmed {
  color:blue !important;
}
.htDimmed + .htDimmed, th+.htDimmed {
    background: rgba(13, 148, 136, 0.45) !important ;
    color:#000 !important;
}
.wtSpreader .listbox{
background:#eee !important;
}
.select-all{
	position: absolute;
    top: 12px;
    z-index: 9999;
    left: 70px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Sales And Marketing</a></li>
				<li><a x-ui-sref="app.master.vessel">Customer Service
						Department</a></li>
				<li><a x-ui-sref="app.salesmarketing.bookingrequest.list">Booking
						Request </a></li>
				<li><a x-ui-sref="app.salesmarketing.bookingrequest.add">Add</a>
				</li>
			</ol>
		</div>
 <input type="hidden" value="F0140" id="form_code_id">
  <div class="panel-body ">
			<form class="form-horizontal" method="POST" name="bookingRequestForm"
				novalidate>
				<div class="row book-widget-row">
					<div class="col-md-2">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-3  control-label">Vessel</label>
								<div class="col-md-9 inputGroupContainer">
									<selectivity list="vesselList"
										ng-model="bookingRequest.vesselId"
										property="bookingRequest.vesselId" id="vesselId"
										object="vesselId" name="vesselId" validation="required"
										friendly-name="Vessel Name" form-name="bookingRequestForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-2">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-3 control-label">Voyage</label>
								<div class="col-md-9 inputGroupContainer">
									<selectivity list="voyageList"
										ng-model="bookingRequest.voyageNo"
										property="bookingRequest.voyageNo" id="voyageNo"
										object="voyageNo" name="voyageNo" validation="required"
										friendly-name="Voyage Name" form-name="bookingRequestForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-2 ">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-3 control-label">Service</label>
								<div class="col-md-9 inputGroupContainer">
									<label class="control-label text-left">{{bookingRequest.sectorId}}</label>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-2 ">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-3 control-label">POL</label>
								<div class="col-md-9 inputGroupContainer">
									<select ng-model="pol" multiple="multiple" id="pol" name="pol"
										ng-options="option for option in polList">
									</select>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-2 ">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-3 control-label">POD</label>
								<div class="col-md-9 inputGroupContainer">
									<selectivity list="podList" ng-model="pod" property="pod"
										id="pod" name="pod" form-name="bookingRequestForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="well book-widget-well">
					<div class="row">
						<div class="col-md-12">
							<div class="table-responsive">
								<table
									class="table table-striped table-hover dataTable no-footer" ng-if="rowCollection.length > 0">
									<thead class="dataTables-Main-Head">
										<tr>
											<th class="width_1 subTable-brs"><label
												class="i-checks m-b-none"><input type="checkbox" 
													 ng-model="select1" ng-click="selectAll(select1)">
													<i></i></label></th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Customer</th>
											<th class="width_15 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Stack</th>
											<th class="width_15 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Pol</th>
											<th class="width_7 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Pod</th>
											<th class="width_7 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Fpod</th>
											<th class="width_7 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Slot</th>
											<th class="width_7 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Sub Slot</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">M20</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">M40</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">M45</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">D20</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">D40</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">D45</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">R20</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">R40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">OOG20</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">OOG40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">RI20</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">RI40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Flexi 20</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Flexi 40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Im51 20</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Im51 40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Slot Loss</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Total Teus</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Weight</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">MH40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">DH40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">RH40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">DI20</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">DI40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">MI20</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">MI40</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Special</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Remarks</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Wo</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Invoice To</th>
											<th class="width_5 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Im Charge</th>
											<th class="width_6 subTable-brs w-s-no"
												style="text-align: center; padding: 5px;">Shipment</th>
										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="bookingRequest in displayedCollection">
											<td class="subTable-brs"><label
												class="i-checks m-b-none"
												ng-if="bookingRequest.approvedBy!='Y'"><input
													type="checkbox" name="post[]"
													ng-model="bookingRequest.delete"
													ng-change="selectcheck(bookingRequest)"><i></i></label></td>
											<td
												class="width_6 subTable-brs  padding-number-align  w-s-no">{{bookingRequest.mlo}}</td>
											<td
												class="width_15 subTable-brs  padding-number-align  w-s-no">{{bookingRequest.stack}}</td>
											<td
												class="width_15 subTable-brs  padding-number-align  w-s-no">{{bookingRequest.pol}}</td>
											<td
												class="width_7 subTable-brs  padding-number-align  w-s-no">{{bookingRequest.pod}}</td>
											<td
												class="width_7 subTable-brs  padding-number-align  w-s-no">{{bookingRequest.fpod}}</td>
											<td
												class="width_7 subTable-brs  padding-number-align  w-s-no">{{bookingRequest.slotShortName}}</td>
											<td
												class="width_7 subTable-brs  padding-number-align  w-s-no">{{bookingRequest.subslotShortName}}</td>
											<td
												class="width_6 subTable-brs  padding-number-align text-right w-s-no">{{bookingRequest.m20}}</td>
											<td
												class="width_6 subTable-brs  padding-number-align text-right w-s-no">{{bookingRequest.m40}}</td>
											<td
												class="width_6 subTable-brs  padding-number-align text-right w-s-no">{{bookingRequest.m45}}</td>
											<td
												class="width_6 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.d20}}</td>
											<td
												class="width_6 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.d40}}</td>
											<td
												class="width_6 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.d45}}</td>
											<td
												class="width_6 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.r20}}</td>
											<td
												class="width_6 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.r40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.oog20}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.oog40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.ri20}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.ri40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.flexi20}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.flexi40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.im51_20}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.im51_40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.oogsl}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.totTues}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.weight}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.mh40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.dh40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.rh40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.di20}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.di40}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.mi20}}</td>
											<td
												class="width_5 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.mi40}}</td>
											<td class="width_6 subTable-brs padding-number-align  w-s-no">{{bookingRequest.special}}</td>
											<td class="width_6 subTable-brs padding-number-align  w-s-no">{{bookingRequest.remarks}}</td>
											<td
												class="width_6 subTable-brs padding-number-align text-right w-s-no">{{bookingRequest.wo}}</td>
											<td class="width_6 subTable-brs padding-number-align  w-s-no">{{bookingRequest.invoiceToShort}}</td>
											<td class="width_6 subTable-brs padding-number-align  w-s-no">{{bookingRequest.imCharge}}</td>
											<td class="width_6 subTable-brs padding-number-align  w-s-no">{{bookingRequest.shipment}}</td>
										</tr>
									</tbody>
								</table>
								<span ng-if="!rowCollection.length>0">No Record Found</span>
							</div>
						</div>
					</div>
				</div>
			</form>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button id="add" ng-model="add"
							class="btn btn-success btn-sm btn-valid" type="button"
							data-ng-click="deleteAll()">
							<i class="fa fa-save"></i> Delete
						</button>
						<button class="btn btn-danger btn-sm" type="button" id="cancel"
							ng-click="cancel();">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</div><!-- //12 -->
  	</div> <!-- /row -->
</div>
<style>
.toast {
	width: 450px !important;
}
</style>