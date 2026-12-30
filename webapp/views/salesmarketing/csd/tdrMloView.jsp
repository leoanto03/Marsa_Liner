
<style>
.custom-color-1 .table-striped>tbody>tr>td {
	border: 1px solid rgba(8, 8, 8, 0.15);
	border-bottom: none;
	color: #1a1a1a;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 12px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 12px;
}

.icon-autoscroll-disabled {
	/*   display: inline-block; */
	background-color: rgba(255, 0, 0, 0.57) !important;
}

.strike {
	text-decoration: line-through;
}

.bold {
	font-weight: bold;
}

.red {
	color: red;
}

.has-error {
	color: red;
	background-color: yellow;
}

.orange {
	color: orange;
}

.sticky-col {
	position: sticky;
	position: -webkit-sticky;
	background-color: white;
}

.first-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 0px;
}

.sec-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 85px;
}

.bl-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 100px;
}

.third-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 170px;
}

.fourth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 255px;
}

.fifth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 340px;
}

.sixth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 425px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<!--  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a> Operations </a>
    </li>
    <li>
     <a>Vessel Report</a>
    </li>
    <li>
     <a>Cargo Arrival Notice</a>
    </li>
   </ol> -->
	</div>
	<div class="panel panel-default">
		<form class="form-horizontal" novalidate>
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-6 col-lg-6">
					<fieldset>

						<div class="form-group">
							<label class="col-md-6 control-label"> VOYAGE :</label>
							<div class="col-md-6">
								<!-- <input type="text" class="form-control input-sm"
									ng-model="itdrMloBean.voyageWithDir"
									name="voyageWithDir" friendly-name="voyageWithDir"> -->
									<label class="col-md-12 control-label" style="text-align: left;">{{itdrMloBean.voyage}}</label>
							</div>
						</div>



						<div class="form-group">
							<label class="col-md-6 control-label"> VESSEL :</label>
							<div class="col-md-6">
								<!-- <input type="text" class="form-control input-sm" readonly
									ng-model="itdrMloBean.vesselCode" name="vesselCode"
									friendly-name="vesselCode"> -->
									<label class="col-md-12 control-label" style="text-align: left;">{{itdrMloBean.vesselCode}}</label>
							</div>
						</div>


						<div class="form-group">
							<label class="col-md-6 control-label"> PORT (POL) :</label>
							<div class="col-md-6">
								 <input type="text" class="form-control input-sm"
									ng-model="itdrMloBean.pol" name="port"
									friendly-name="port"> 
									<!-- <label class="col-md-12 control-label" style="text-align: left;">{{itdrMloBean.pol}}</label> -->
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label"> Sailing Date :</label>


							<div class="input-group input-append date" id="saildate">
                                    <!-- <label class="col-md-12 control-label" style="text-align: left;">{{itdrMloBean.saildate}}</label> -->
								 <input type="text" class="form-control input-sm" name="saildate"
									id="eta" ng-model="itdrMloBean.saildate"
									placeholder='dd/mm/yyyy' /> <span
									class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span>
								</span> 
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label"> POD :</label>
							<div class="col-md-6">

								<input type="text" class="form-control input-sm"
									ng-model="itdrMloBean.port" name="port"
									friendly-name="port"> 
									 <!-- <label class="col-md-12 control-label" style="text-align: left;">{{itdrMloBean.port}}</label>  -->


							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label"> ROTATION NO :</label>
							<div class="col-md-6">
								 <input type="text" class="form-control input-sm"
									ng-model="itdrMloBean.rotationNo" name="rotationNo"
									friendly-name="rotationNo"> 
									 <!-- <label class="col-md-12 control-label" style="text-align: left;">{{itdrMloBean.rotationNo}}</label> -->
							</div>
						</div>


						<div class="form-group">
							<label class="col-md-6 control-label"> NEXT VOYAGE :</label>
							<div class="col-md-6">
								 <input type="text" class="form-control input-sm"
									ng-model="itdrMloBean.nextVoyage" name="nextVoyage"
									friendly-name="nextVoyage"> 
									<!-- <label class="col-md-12 control-label" style="text-align: left;">{{itdrMloBean.nextVoyage}}</label> -->
							</div>
						</div>

					</fieldset>
				</div>
			</div>

		</form>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>

		<!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Cargo Arrival Notice</a>
    </li>
   </ol> -->
	</div>
	<div class="row">
		<div class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12"
			data-st-table="displayedCollection"
			data-st-safe-src="tdrDetailsbean" id="tdrDetailsbeanNotice">
			<div class="col-sm-9 col-md-9 col-lg-9"></div>
			<div class="col-sm-3 col-md-3 col-lg-3 pull-right">
				<input type="text" st-search=""
					class="form-control input-sm p-tb-5 bg-white rounded padder"
					placeholder="Search">
			</div>
			<div class="col-sm-12 col-md-12 col-lg-12">


				<div class="widget-body no-padding ">
					<div class="table-responsive ">

						<table id="dt_basic" border=1 cellspacing=0 cellpadding=0
							bordercolor="#808080"
							class="table table-striped table-bordered table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_10 sticky-col first-col" rowspan="2">Loading Id</th>
									<th class="width_35 sticky-col bl-col" rowspan="2">BL NO</th>
									<th class="width_35 sticky-col sec-col" rowspan="2">Customer</th>
									<th class="width_4 sticky-col third-col" rowspan="2">POL</th>
									<th class="width_4 sticky-col fourth-col" rowspan="2">FPOD</th>
									<th class="width_4 sticky-col fifth-col" rowspan="2">SLOT</th>
									<th class="width_4 sticky-col sixth-col" rowspan="2">SUB
										SLOT</th>
									<th class="width_7 text-center" colspan="17">NO OF
										CONTAINERS</th>
									<th class="width_7 text-center" colspan="3">TOTAL</th>
									<th class="width_3" rowspan="2">MAIL</th>
									<th class="width_3" rowspan="2">CONTAINER DETAILS</th>
									<th class="width_3" rowspan="2">WO Pending</th>
									<th class="width_9" rowspan="2">REMARKS</th>
									<th class="width_3" rowspan="2">STACK</th>
									<th class="width_3" rowspan="2">SPECIAL</th>
									<th class="width_15" rowspan="2">EMAIL_ID'S</th>
								</tr>
								<tr>
									<th class="width_1">M20</th>
									<th class="width_1">M40</th>
									<th class="width_1">M45</th>
									<th class="width_1">D20</th>
									<th class="width_1">D40</th>
									<th class="width_1">D45</th>
									<th class="width_1">R20</th>
									<th class="width_1">R40</th>
									<th class="width_1">OOG20</th>
									<th class="width_1">OOG40</th>
									<th class="width_1">RI20</th>
									<th class="width_1">RI40</th>
									<th class="width_1">IM51-20</th>
									<th class="width_1">IM51-40</th>
									<th class="width_1">FLEXI-20</th>
									<th class="width_1">FLEXI-40</th>
									<th class="width_1">Slot Loss</th>
									<th class="width_1">20'S</th>
									<th class="width_1">40"S</th>
									<th class="width_1">Total Teus</th>
								</tr>
							</thead>

							<tbody>

								<tr
									data-ng-repeat="(trIndex, tdrDetailsbean) in displayedCollection"
									ng-class="tdrDetailsbean.mloemail!=null  ? 'icon-autoscroll' : 'icon-autoscroll-disabled'">

									<td class="sticky-col first-col"><b
										data-ng-if="tdrDetailsbean.original==false && tdrDetailsbean.copy==true ">Copy
											- </b>{{tdrDetailsbean.loadingid}}<span
										data-ng-if="tdrDetailsbean.original==true || tdrDetailsbean.original!=false"
										class="ng-scope">
										<!-- <i
											data-ng-class="!objCorrection.isSubList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
											
											class="glyphicon glyphicon-plus"></i> -->
											</span></td>
											<!-- data-ng-click="loadSubList($index,tdrDetailsbean)" -->
									<td class="sticky-col  bl-col">{{tdrDetailsbean.blno}}</td>
									<td class="sticky-col  sec-col">{{tdrDetailsbean.mlo}}</td>
									<td class="sticky-col third-col">{{tdrDetailsbean.pol}}</td>
									<td class="sticky-col fourth-col">{{tdrDetailsbean.fpod}}</td>
									<td class="sticky-col fifth-col">{{tdrDetailsbean.slot}}</td>
									<td class="sticky-col sixth-col">{{tdrDetailsbean.subSlot}}</td>
									<td><input type="text"
										value={{tdrDetailsbean.m20}}
										ng-model="tdrDetailsbean.m20" id="m20"
										ng-model="tdrDetailsbean.m20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.m40}}
										ng-model="tdrDetailsbean.m40" id="m40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.m45}}
										ng-model="tdrDetailsbean.m45" id="m45"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.d20}}
										ng-model="tdrDetailsbean.d20" id="d20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.d40}}
										ng-model="tdrDetailsbean.d40" id="d40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.d45}}
										ng-model="tdrDetailsbean.d45" id="d45"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.r20}}
										ng-model="tdrDetailsbean.r20" id="r20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.r40}}
										ng-model="tdrDetailsbean.r40" id="r40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.oog20}}
										ng-model="tdrDetailsbean.oog20" id="oog20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.oog40}}
										ng-model="tdrDetailsbean.oog40" id="oog40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.ri20}}
										ng-model="tdrDetailsbean.ri20" id="ri20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.ri40}}
										ng-model="tdrDetailsbean.ri40" id="ri40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.imco20}}
										ng-model="tdrDetailsbean.imco20" id="imco20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.imco40}}
										ng-model="tdrDetailsbean.imco40" id="imco40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.flexi20}}
										ng-model="tdrDetailsbean.flexi20" id="flexi20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.flexi40}}
										ng-model="tdrDetailsbean.flexi40" id="flexi40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.slotloss}}
										ng-model="tdrDetailsbean.slotloss" id="slotloss"
										style="width: 34px; text-align: center;" /></td>

									<td><input type="text"
										value={{tdrDetailsbean.sum20}}
										ng-model="tdrDetailsbean.sum20" id="sum20"
										style="width: 34px; text-align: center;" /></td>

									<td><input type="text"
										value={{tdrDetailsbean.sum40}}
										ng-model="tdrDetailsbean.sum40" id="sum40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{tdrDetailsbean.teus}}
										ng-model="tdrDetailsbean.teus" id="teus"
										style="width: 34px; text-align: center;" /></td>

									<td><label class="i-checks m-b-none"><input
											type="checkbox"
											data-ng-model="tdrDetailsbean.check"
											ng-click="checkAlert(tdrDetailsbean)">
											<i></i></label></td>
									<td><label class="i-checks m-b-none"><input
											type="checkbox"
											data-ng-model="tdrDetailsbean.check1">
											<i></i></label></td>
									<td><label class="i-checks m-b-none"><input
											type="checkbox"
											data-ng-model="tdrDetailsbean.wonocheck">
											<i></i></label></td>

									<td><textarea rows="2" cols="50"
											ng-model="tdrDetailsbean.remarks">  {{tdrDetailsbean.remarks}} </textarea>
									</td>
									<td>{{tdrDetailsbean.stack}}</td>
									<td>{{tdrDetailsbean.special}}</td>
									<td><textarea rows="4" cols="50"
											ng-model="tdrDetailsbean.tdremail"> {{tdrDetailsbean.tdremail}} </textarea>
									</td>

									<!-- <td>{{tdrDetailsbean.remarks}}</td>
															<td>{{tdrDetailsbean.mloemail}}</td> -->
								</tr>
							</tbody>
						</table>

					</div>
				</div>
			</div>
		</div>
	</div>
</div>
<div class="form-actions">
	<div class="row">

		<div class="col-sm-12 col-md-12 col-lg-12">
			<button class="btn btn-success" type="button"
				ng-click="bulkMail(itdrMloBean,tdrDetailsbean)">
				<i class="icon-envelope green "></i>Bulk Mail
			</button>

			<button class="btn btn-success" type="button"
				ng-click="print(itdrMloBean,tdrDetailsbean)">
				<i class="fa fa-print" aria-hidden="true"></i> Print
			</button>
			<button class="btn btn-danger" ng-click="cancel()" type="button">
				Cancel</button>
		</div>
	</div>
</div>
<%--     <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer> --%>
