<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}

.p-b-50 {
	padding-bottom: 50px !important;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}

.card {
	transform: perspective(800px) translate3d(0px, 0px, -250px)
		rotateX(0deg) scale(0.9, 0.9);
	border-radius: 15px;
	border: 2px solid 98cce5;
	/* background-image: linear-gradient(to right top, #a6f9f2, #9df8ef, #94f7ec, #8bf5e9, #82f4e6, #7cf4e6, #75f5e6, #6ef5e6, #68f7ea, #62f9ed, #5cfbf1, #54fdf5); */
	box-shadow: 0 70px 40px -20px rgb(0 0 0/ 10%);
	transition: 0.4s ease-in-out transform;
	height: 50px;
	width: 13%;
	text-align: center;
	cursor: pointer;
	display: flex;
	flex-direction: column;
	justify-content: center;
	background: #13c5bd;
}

.container {
width: 100%;
padding: 15px;
box-shadow: 0 2px 16px rgba(0,0,0,.1);
border-radius: 20px;
background-color: snow;
}

.bold-line {
	border: none;
	height: 3px; /* You can adjust the thickness here */
	background-color: black; /* You can change the color here */
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}

.tab_box {
	width: 100%;
	display: flex;
	justify-content: space-around;
	align-items: center;
}

.tab_box .tab-btn {
	font-size: 20px;
	font-weight: 600;
	color: #919191;
	background: none;
	border: none;
	padding: 18px;
	cursor: pointer;
}

.tab_box .tab-btn.active {
	color: #7360ff;
}

.content_box {
	padding: 20px;
}

.content_box .content {
	display: none;
	animation: moving .5s ease;
}

@
keyframes moving {
	from {transform: translateX(50px);
	opacity: 0;
}

to {
	transform: translateX(0px);
	opacity: 1;
}

}
.content_box .content.active {
	display: block;
	padding: 10px;
}

.content_box .content h2 {
	margin-bottom: 10px;
}

</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="dfExcessLoadingReportViewForm">

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-2 control-label" style="font-size: medium;font-weight: 600;">Voyage</label>
								<label class="col-md-4 col-md-offset-2 control-label"
									style="margin-left: -13%;font-size: medium;">{{viewData.voyageid}}</label>
							</div>
						</fieldset>
					</div>
				</div>

				<!-- FIRST SET START -->
				<div class="container">
					<div class="tab_box">
						<button class="tab_btn active" style="border-radius: 10px;background-color: aqua;font-size: x-large;font-weight: bolder;">SAGT - INIXE</button>
						<button class="tab_btn" style="border-radius: 10px;background-color: lawngreen;font-size: x-large;font-weight: bolder;">INIXE - SAGT</button>
						<button class="tab_btn" style="border-radius: 10px;background-color: darkorange;font-size: x-large;font-weight: bolder;">SAGT - INCOK</button>
						<button class="tab_btn" style="border-radius: 10px;background-color: gold;font-size: x-large;font-weight: bolder;">INCOK - SAGT</button>
					</div>
					<div class="content_box">
						<div class="content active" style="border-radius: 20px;border-style: solid;border-width: 1px;">
							<h2 style="background-color: aqua;display: flex;justify-content: space-evenly;font-weight: 600;">SAGT - INIXE</h2>

							<div class="panel panel-default panel-default-list"
								st-table="displayedCollection" st-safe-src="searchList">

								<div class="panel-body padding-0">
									<div class="table-responsive ">
										<table id="dt_basic"
											class="table table-striped table-bordered table-hover dataTable no-footer"
											width="100%" role="grid" aria-describedby="dt_basic_info">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_7 text-center">Vessel</th>
													<th class="width_7 text-center">Voyage</th>
													<th class="width_7 text-center">Sector</th>
													<th class="width_7 text-center">Sub slot</th>
													<th class="width_15 text-center">Sailing Date</th>
													<th class="width_7 text-center">POL</th>
													<th class="width_7 text-center">POD</th>
													<th class="width_15 text-center">M-20</th>
													<th class="width_7 text-center">M-40</th>
													<th class="width_7 text-center">M-45</th>
													<th class="width_7 text-center">D-20</th>
													<th class="width_7 text-center">D-40</th>
													<th class="width_7 text-center">D-45</th>
													<th class="width_7 text-center">R-20</th>
													<th class="width_7 text-center">R-40</th>
													<th class="width_7 text-center">IMCO-20</th>
													<th class="width_7 text-center">IMCO-40</th>
													<th class="width_7 text-center">IMCO20 5.1</th>
													<th class="width_7 text-center">IMCO40 5.1</th>
													<th class="width_7 text-center">FLEXI-20</th>
													<th class="width_7 text-center">FLEXI-40</th>
													<th class="width_7 text-center">Total Teus</th>
													<th class="width_7 text-center">Total Tons</th>
													<th class="width_7 text-center">OOG SLOT LOSS</th>
													<th class="width_7 text-center">Remarks</th>
												</tr>
											</thead>

											<tbody class="dataTables-Main-Body">
												<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
													ng-repeat="objLoadingSummary in displayedCollection">
													<td>{{objLoadingSummary.vessel}}</td>
													<td>{{objLoadingSummary.voyageid}}</td>
													<td>{{objLoadingSummary.sectorid}}</td>
													<td>{{objLoadingSummary.subslot}}</td>
													<td>{{objLoadingSummary.dfsailingdate}}</td>
													<td>{{objLoadingSummary.pol}}</td>
													<td>{{objLoadingSummary.pod}}</td>
													<td>{{objLoadingSummary.m20}}</td>
													<td>{{objLoadingSummary.m40}}</td>
													<td>{{objLoadingSummary.m45}}</td>
													<td>{{objLoadingSummary.d20}}</td>
													<td>{{objLoadingSummary.d40}}</td>
													<td>{{objLoadingSummary.d45}}</td>
													<td>{{objLoadingSummary.r20}}</td>
													<td>{{objLoadingSummary.r40}}</td>
													<td>{{objLoadingSummary.imco_20}}</td>
													<td>{{objLoadingSummary.imco_40}}</td>
													<td>{{objLoadingSummary.imco51_20}}</td>
													<td>{{objLoadingSummary.imco51_40}}</td>
													<td>{{objLoadingSummary.flexi_20}}</td>
													<td>{{objLoadingSummary.flexi_40}}</td>
													<td>{{objLoadingSummary.loadteus}}</td>
													<td>{{objLoadingSummary.loadtons}}</td>
													<td>{{objLoadingSummary.slotLoss}}</td>
													<td>{{objLoadingSummary.remarks}}</td>
												</tr>
												<tr x-ng-show="showEmptyLabel">
													<td colspan="6" class="text-center">No Records Found</td>
												</tr>
											</tbody>
										</table>
									</div>
									<footer class="panel-footer">
										<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
									</footer>
								</div>
							</div>

							<div class="row book-widget-row" style="padding-left: 1%;padding-top: 10px;">
								<div class="col-sm-9 col-md-9 col-lg-10">
									<fieldset>
										<div class="form-group form-group-label-left">
											<label class="col-md-1 control-label" style="padding: 29px;width: fit-content;background-color: #42a5f5;margin-top: 3px;color: #fff;
											font-family: system-ui;-webkit-font-smoothing: antialiased;font-weight: 650;">DF Invoice</label>
											<div class="panel panel-default panel-default-list"
												st-table="dfInvCollection" st-safe-src="dfInvList">

												<div class="panel-body padding-0">
													<div class="table-responsive ">
														<table id="dt_basic"
															class="table table-striped table-bordered table-hover dataTable no-footer"
															width="100" role="grid" aria-describedby="dt_basic_info">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_7 text-center">Quotation No</th>
																	<th class="width_7 text-center">Invoice No</th>
																	<th class="width_7 text-center">Invoice Date</th>
																	<th class="width_7 text-center">Invoice Amount</th>
																	<th class="width_7 text-center">Provision Amount</th>
																	<th class="width_7 text-center">Reference Number</th>
																</tr>
															</thead>

															<tbody class="dataTables-Main-Body">
																<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																	ng-repeat="(trIndex, row) in dfInvList">
																	<td class="width_7 text-center">{{row.quotation_no}}</td>
																	<td class="width_7 text-center">{{row.invoice_no}}</td>
																	<td class="width_7 text-center">{{row.invoiceDt}}</td>
																	<td class="width_7 text-center">{{row.inv_amount}}</td>
																	<td
																		ng-if="row.inv_amount == 0 && row.prov_amount > 0 && (row.jv_number == '' || row.jv_number == '-' || row.jv_number == 'null')"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" /></td>
																	<td
																		ng-if="row.prov_amount > 0 && row.jv_number != '' && row.jv_number != '-'"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" disabled="true" /></td>
																	<td ng-if="row.inv_amount > 0">{{row.prov_amount}}</td>
																	<td class="width_7 text-center">{{row.jv_number}}</td>
																</tr>
																<tr x-ng-show="showEmptyLabel">
																	<td colspan="6" class="text-center">No Records
																		Found</td>
																</tr>
															</tbody>
														</table>
													</div>
												</div>
											</div>
										</div>
										<div class="form-group form-group-label-left">
											<div>
												<label class="col-md-1 control-label" style="padding: 29px;width: fit-content;background-color: #42a5f5;margin-top: 3px;color: #fff;
											font-family: system-ui;-webkit-font-smoothing: antialiased;font-weight: 650;">Excess Invoice</label>
											</div>
											<div class="panel panel-default panel-default-list"
												st-table="dfExInvCollection" st-safe-src="dfExInvList">

												<div class="panel-body padding-0">
													<div class="table-responsive ">
														<table id="dt_basic"
															class="table table-striped table-bordered table-hover dataTable no-footer"
															width="100%" role="grid" aria-describedby="dt_basic_info">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_7 text-center">Excess Quote</th>
																	<th class="width_7 text-center">Provision Amount</th>
																	<th class="width_7 text-center">Reference Number</th>
																</tr>
															</thead>
															<tbody class="dataTables-Main-Body">
																<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																	ng-repeat="(trIndex, row) in dfExInvList">
																	<td class="width_7 text-center">{{row.quotation_no}}</td>
																	<td ng-if="row.exc_jv_number == '' || row.exc_jv_number == '-' || row.exc_jv_number == 'null'"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" /></td>
																	<td ng-if="row.exc_jv_number != '-' && row.exc_jv_number != ''"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" disabled="true" /></td>
																	<td class="width_7 text-center">{{row.exc_jv_number}}</td>
																</tr>
																<tr x-ng-show="showEmptyLabel">
																	<td colspan="6" class="text-center">No Records
																		Found</td>
																</tr>
															</tbody>
														</table>
													</div>
												</div>
											</div>
										</div>
									</fieldset>

									<div class="col-sm-2 col-md-2 col-lg-2"
										style="padding-left: 110%; margin-top: -10%; display: flex; flex-direction: column-reverse; flex-wrap: wrap; align-items: center;">
										<button id="exportXl" type="button"
											class="btn btn-success btn-m"
											ng-click="export(viewData,portlist1)">Excess Report</button>
										<a id="excelExportDF" style="display: none"
											ng-href={{viewData.filePath}} download={{viewData.fileName}}></a>
										<button class="btn btn-primary" ng-if="temp"
											ng-click="openDatePopup(1,viewData,portlist1)">
											Submit</button>
									</div>

								</div>
							</div>
						</div>
						<!-- FIRST SET END -->
						<!-- SECOND SET START -->
						<div class="content" style="border-radius: 20px;border-style: solid;border-width: 1px;">
							<h2 style="background-color: lawngreen;display: flex;justify-content: space-evenly;font-weight: 600;">INIXE - SAGT</h2>
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollection1" st-safe-src="searchList1">

								<div class="panel-body padding-0">
									<div class="table-responsive ">
										<table id="dt_basic"
											class="table table-striped table-bordered table-hover dataTable no-footer"
											width="100%" role="grid" aria-describedby="dt_basic_info">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_7 text-center">Vessel</th>
													<th class="width_7 text-center">Voyage</th>
													<th class="width_7 text-center">Sector</th>
													<th class="width_7 text-center">Sub slot</th>
													<th class="width_15 text-center">Sailing Date</th>
													<th class="width_7 text-center">POL</th>
													<th class="width_7 text-center">POD</th>
													<th class="width_15 text-center">M-20</th>
													<th class="width_7 text-center">M-40</th>
													<th class="width_7 text-center">M-45</th>
													<th class="width_7 text-center">D-20</th>
													<th class="width_7 text-center">D-40</th>
													<th class="width_7 text-center">D-45</th>
													<th class="width_7 text-center">R-20</th>
													<th class="width_7 text-center">R-40</th>
													<th class="width_7 text-center">IMCO-20</th>
													<th class="width_7 text-center">IMCO-40</th>
													<th class="width_7 text-center">IMCO20 5.1</th>
													<th class="width_7 text-center">IMCO40 5.1</th>
													<th class="width_7 text-center">FLEXI-20</th>
													<th class="width_7 text-center">FLEXI-40</th>
													<th class="width_7 text-center">Total Teus</th>
													<th class="width_7 text-center">Total Tons</th>
													<th class="width_7 text-center">OOG SLOT LOSS</th>
													<th class="width_7 text-center">Remarks</th>
												</tr>
											</thead>

											<tbody class="dataTables-Main-Body">
												<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
													ng-repeat="objLoadingSummary in displayedCollection1">
													<td>{{objLoadingSummary.vessel}}</td>
													<td>{{objLoadingSummary.voyageid}}</td>
													<td>{{objLoadingSummary.sectorid}}</td>
													<td>{{objLoadingSummary.subslot}}</td>
													<td>{{objLoadingSummary.dfsailingdate}}</td>
													<td>{{objLoadingSummary.pol}}</td>
													<td>{{objLoadingSummary.pod}}</td>
													<td>{{objLoadingSummary.m20}}</td>
													<td>{{objLoadingSummary.m40}}</td>
													<td>{{objLoadingSummary.m45}}</td>
													<td>{{objLoadingSummary.d20}}</td>
													<td>{{objLoadingSummary.d40}}</td>
													<td>{{objLoadingSummary.d45}}</td>
													<td>{{objLoadingSummary.r20}}</td>
													<td>{{objLoadingSummary.r40}}</td>
													<td>{{objLoadingSummary.imco_20}}</td>
													<td>{{objLoadingSummary.imco_40}}</td>
													<td>{{objLoadingSummary.imco51_20}}</td>
													<td>{{objLoadingSummary.imco51_40}}</td>
													<td>{{objLoadingSummary.flexi_20}}</td>
													<td>{{objLoadingSummary.flexi_40}}</td>
													<td>{{objLoadingSummary.loadteus}}</td>
													<td>{{objLoadingSummary.loadtons}}</td>
													<td>{{objLoadingSummary.slotLoss}}</td>
													<td>{{objLoadingSummary.remarks}}</td>
												</tr>
												<tr x-ng-show="showEmptyLabel">
													<td colspan="6" class="text-center">No Records Found</td>
												</tr>
											</tbody>
										</table>
									</div>
									<footer class="panel-footer">
										<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
									</footer>
								</div>
							</div>

							<div class="row book-widget-row" style="padding-left: 1%;padding-top: 10px;">
								<div class="col-sm-9 col-md-9 col-lg-10">
									<fieldset>
										<div class="form-group form-group-label-left">
											<label class="col-md-1 control-label" style="padding: 29px;width: fit-content;background-color: #42a5f5;margin-top: 3px;color: #fff;
											font-family: system-ui;-webkit-font-smoothing: antialiased;font-weight: 650;">DF Invoice</label>
											<div class="panel panel-default panel-default-list"
												st-table="dfInvCollection" st-safe-src="dfInvList1">

												<div class="panel-body padding-0">
													<div class="table-responsive ">
														<table id="dt_basic"
															class="table table-striped table-bordered table-hover dataTable no-footer"
															width="100" role="grid" aria-describedby="dt_basic_info">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_7 text-center">Quotation No</th>
																	<th class="width_7 text-center">Invoice No</th>
																	<th class="width_7 text-center">Invoice Date</th>
																	<th class="width_7 text-center">Invoice Amount</th>
																	<th class="width_7 text-center">Provision Amount</th>
																	<th class="width_7 text-center">Reference Number</th>
																</tr>
															</thead>

															<tbody class="dataTables-Main-Body">
																<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																	ng-repeat="(trIndex, row) in dfInvList1">
																	<td class="width_7 text-center">{{row.quotation_no}}</td>
																	<td class="width_7 text-center">{{row.invoice_no}}</td>
																	<td class="width_7 text-center">{{row.invoiceDt}}</td>
																	<td class="width_7 text-center">{{row.inv_amount}}</td>
																	<td
																		ng-if="row.inv_amount == 0 && row.prov_amount > 0 && (row.jv_number == '' || row.jv_number == '-' || row.jv_number == 'null')"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" /></td>
																	<td
																		ng-if="row.prov_amount > 0 && row.jv_number != '' && row.jv_number != '-'"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" disabled="true" /></td>
																	<td ng-if="row.inv_amount > 0">{{row.prov_amount}}</td>
																	<td class="width_7 text-center">{{row.jv_number}}</td>
																</tr>
																<tr x-ng-show="showEmptyLabel">
																	<td colspan="6" class="text-center">No Records
																		Found</td>
																</tr>
															</tbody>
														</table>
													</div>
												</div>
											</div>
										</div>
										<div class="form-group form-group-label-left">
											<div>
												<label class="col-md-1 control-label" style="padding: 29px;width: fit-content;background-color: #42a5f5;margin-top: 3px;color: #fff;
											font-family: system-ui;-webkit-font-smoothing: antialiased;font-weight: 650;">Excess Invoice</label>
											</div>
											<div class="panel panel-default panel-default-list"
												st-table="dfExInvCollection" st-safe-src="dfExInvList1">

												<div class="panel-body padding-0">
													<div class="table-responsive ">
														<table id="dt_basic"
															class="table table-striped table-bordered table-hover dataTable no-footer"
															width="100%" role="grid" aria-describedby="dt_basic_info">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_7 text-center">Excess Quote</th>
																	<th class="width_7 text-center">Provision Amount</th>
																	<th class="width_7 text-center">Reference Number</th>
																</tr>
															</thead>
															<tbody class="dataTables-Main-Body">
																<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																	ng-repeat="(trIndex, row) in dfExInvList1">
																	<td class="width_7 text-center">{{row.quotation_no}}</td>																	
																	<td ng-if="row.exc_jv_number == '' || row.exc_jv_number == '-' || row.exc_jv_number == 'null'"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" /></td>
																	<td ng-if="row.exc_jv_number != '-' && row.exc_jv_number != ''"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" disabled="true" /></td>
																	<td class="width_7 text-center">{{row.exc_jv_number}}</td>
																</tr>
																<tr x-ng-show="showEmptyLabel">
																	<td colspan="6" class="text-center">No Records
																		Found</td>
																</tr>
															</tbody>
														</table>
													</div>
												</div>
											</div>
										</div>
									</fieldset>

									<div class="col-sm-2 col-md-2 col-lg-2"
										style="padding-left: 110%; margin-top: -10%; display: flex; flex-direction: column-reverse; flex-wrap: wrap; align-items: center;">
										<button id="exportXl1" type="button"
											class="btn btn-success btn-m"
											ng-click="export(viewData,portlist2)">Excess Report</button>
										<a id="excelExportDF1" style="display: none"
											ng-href={{viewData.filePath}} download={{viewData.fileName}}></a>
										<button class="btn btn-primary" ng-if="temp1"
											ng-click="openDatePopup(2,viewData,portlist2)">
											Submit</button>
									</div>

								</div>
							</div>
						</div>

						<!-- SECOND SET END -->
						<!-- Third SET START -->
						<div class="content" style="border-radius: 20px;border-style: solid;border-width: 1px;">
							<h2 style="background-color: darkorange;display: flex;justify-content: space-evenly;font-weight: 600;">SAGT - INCOK</h2>
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollection2" st-safe-src="searchList2">

								<div class="panel-body padding-0">
									<div class="table-responsive ">
										<table id="dt_basic"
											class="table table-striped table-bordered table-hover dataTable no-footer"
											width="100%" role="grid" aria-describedby="dt_basic_info">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_7 text-center">Vessel</th>
													<th class="width_7 text-center">Voyage</th>
													<th class="width_7 text-center">Sector</th>
													<th class="width_7 text-center">Sub slot</th>
													<th class="width_15 text-center">Sailing Date</th>
													<th class="width_7 text-center">POL</th>
													<th class="width_7 text-center">POD</th>
													<th class="width_15 text-center">M-20</th>
													<th class="width_7 text-center">M-40</th>
													<th class="width_7 text-center">M-45</th>
													<th class="width_7 text-center">D-20</th>
													<th class="width_7 text-center">D-40</th>
													<th class="width_7 text-center">D-45</th>
													<th class="width_7 text-center">R-20</th>
													<th class="width_7 text-center">R-40</th>
													<th class="width_7 text-center">IMCO-20</th>
													<th class="width_7 text-center">IMCO-40</th>
													<th class="width_7 text-center">IMCO20 5.1</th>
													<th class="width_7 text-center">IMCO40 5.1</th>
													<th class="width_7 text-center">FLEXI-20</th>
													<th class="width_7 text-center">FLEXI-40</th>
													<th class="width_7 text-center">Total Teus</th>
													<th class="width_7 text-center">Total Tons</th>
													<th class="width_7 text-center">OOG SLOT LOSS</th>
													<th class="width_7 text-center">Remarks</th>
												</tr>
											</thead>

											<tbody class="dataTables-Main-Body">
												<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
													ng-repeat="objLoadingSummary in displayedCollection2">
													<td>{{objLoadingSummary.vessel}}</td>
													<td>{{objLoadingSummary.voyageid}}</td>
													<td>{{objLoadingSummary.sectorid}}</td>
													<td>{{objLoadingSummary.subslot}}</td>
													<td>{{objLoadingSummary.dfsailingdate}}</td>
													<td>{{objLoadingSummary.pol}}</td>
													<td>{{objLoadingSummary.pod}}</td>
													<td>{{objLoadingSummary.m20}}</td>
													<td>{{objLoadingSummary.m40}}</td>
													<td>{{objLoadingSummary.m45}}</td>
													<td>{{objLoadingSummary.d20}}</td>
													<td>{{objLoadingSummary.d40}}</td>
													<td>{{objLoadingSummary.d45}}</td>
													<td>{{objLoadingSummary.r20}}</td>
													<td>{{objLoadingSummary.r40}}</td>
													<td>{{objLoadingSummary.imco_20}}</td>
													<td>{{objLoadingSummary.imco_40}}</td>
													<td>{{objLoadingSummary.imco51_20}}</td>
													<td>{{objLoadingSummary.imco51_40}}</td>
													<td>{{objLoadingSummary.flexi_20}}</td>
													<td>{{objLoadingSummary.flexi_40}}</td>
													<td>{{objLoadingSummary.loadteus}}</td>
													<td>{{objLoadingSummary.loadtons}}</td>
													<td>{{objLoadingSummary.slotLoss}}</td>
													<td>{{objLoadingSummary.remarks}}</td>
												</tr>
												<tr x-ng-show="showEmptyLabel">
													<td colspan="6" class="text-center">No Records Found</td>
												</tr>
											</tbody>
										</table>
									</div>
									<footer class="panel-footer">
										<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
									</footer>
								</div>
							</div>

							<div class="row book-widget-row" style="padding-left: 1%;padding-top: 10px;">
								<div class="col-sm-9 col-md-9 col-lg-10">
									<fieldset>
										<div class="form-group form-group-label-left">
											<label class="col-md-1 control-label" style="padding: 29px;width: fit-content;background-color: #42a5f5;margin-top: 3px;color: #fff;
											font-family: system-ui;-webkit-font-smoothing: antialiased;font-weight: 650;">DF Invoice</label>
											<div class="panel panel-default panel-default-list"
												st-table="dfInvCollection" st-safe-src="dfInvList2">

												<div class="panel-body padding-0">
													<div class="table-responsive ">
														<table id="dt_basic"
															class="table table-striped table-bordered table-hover dataTable no-footer"
															width="100" role="grid" aria-describedby="dt_basic_info">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_7 text-center">Quotation No</th>
																	<th class="width_7 text-center">Invoice No</th>
																	<th class="width_7 text-center">Invoice Date</th>
																	<th class="width_7 text-center">Invoice Amount</th>
																	<th class="width_7 text-center">Provision Amount</th>
																	<th class="width_7 text-center">Reference Number</th>
																</tr>
															</thead>

															<tbody class="dataTables-Main-Body">
																<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																	ng-repeat="(trIndex, row) in dfInvList2">
																	<td class="width_7 text-center">{{row.quotation_no}}</td>
																	<td class="width_7 text-center">{{row.invoice_no}}</td>
																	<td class="width_7 text-center">{{row.invoiceDt}}</td>
																	<td class="width_7 text-center">{{row.inv_amount}}</td>
																	<td
																		ng-if="row.inv_amount == 0 && row.prov_amount > 0 && (row.jv_number == '' || row.jv_number == '-' || row.jv_number == 'null')"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" /></td>
																	<td
																		ng-if="row.prov_amount > 0 && row.jv_number != '' && row.jv_number != '-'"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" disabled="true" /></td>
																	<td ng-if="row.inv_amount > 0">{{row.prov_amount}}</td>
																	<td class="width_7 text-center">{{row.jv_number}}</td>
																</tr>
																<tr x-ng-show="showEmptyLabel">
																	<td colspan="6" class="text-center">No Records
																		Found</td>
																</tr>
															</tbody>
														</table>
													</div>
												</div>
											</div>
										</div>
										<div class="form-group form-group-label-left">
											<div>
												<label class="col-md-1 control-label" style="padding: 29px;width: fit-content;background-color: #42a5f5;margin-top: 3px;color: #fff;
											font-family: system-ui;-webkit-font-smoothing: antialiased;font-weight: 650;">Excess Invoice</label>
											</div>
											<div class="panel panel-default panel-default-list"
												st-table="dfExInvCollection" st-safe-src="dfExInvList2">

												<div class="panel-body padding-0">
													<div class="table-responsive ">
														<table id="dt_basic"
															class="table table-striped table-bordered table-hover dataTable no-footer"
															width="100%" role="grid" aria-describedby="dt_basic_info">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_7 text-center">Excess Quote</th>
																	<th class="width_7 text-center">Provision Amount</th>
																	<th class="width_7 text-center">Reference Number</th>
																</tr>
															</thead>
															<tbody class="dataTables-Main-Body">
																<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																	ng-repeat="(trIndex, row) in dfExInvList2">
																	<td class="width_7 text-center">{{row.quotation_no}}</td>
																	<td ng-if="row.exc_jv_number == '' || row.exc_jv_number == '-' || row.exc_jv_number == 'null'"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" /></td>
																	<td ng-if="row.exc_jv_number != '-' && row.exc_jv_number != ''"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" disabled="true" /></td>
																	<td class="width_7 text-center">{{row.exc_jv_number}}</td>
																</tr>
																<tr x-ng-show="showEmptyLabel">
																	<td colspan="6" class="text-center">No Records
																		Found</td>
																</tr>
															</tbody>
														</table>
													</div>
												</div>
											</div>
										</div>
									</fieldset>

									<div class="col-sm-2 col-md-2 col-lg-2"
										style="padding-left: 110%; margin-top: -10%; display: flex; flex-direction: column-reverse; flex-wrap: wrap; align-items: center;">
										<button id="exportXl2" type="button"
											class="btn btn-success btn-m"
											ng-click="export(viewData,portlist3)">Excess Report</button>
										<a id="excelExportDF2" style="display: none"
											ng-href={{viewData.filePath}} download={{viewData.fileName}}></a>
										<button class="btn btn-primary" ng-if="temp2"
											ng-click="openDatePopup(3,viewData,portlist3)">
											Submit</button>
									</div>

								</div>
							</div>
						</div>
						<!-- Third SET END -->
						<!-- FOURTH SET START -->
						<div class="content" style="border-radius: 20px;border-style: solid;border-width: 1px;">
							<h2 style="background-color: gold;display: flex;justify-content: space-evenly;font-weight: 600;">INCOK - SAGT</h2>
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollection3" st-safe-src="searchList3">

							<div class="panel-body padding-0">
								<div class="table-responsive ">
									<table id="dt_basic"
										class="table table-striped table-bordered table-hover dataTable no-footer"
										width="100%" role="grid" aria-describedby="dt_basic_info">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_7 text-center">Vessel</th>
												<th class="width_7 text-center">Voyage</th>
												<th class="width_7 text-center">Sector</th>
												<th class="width_7 text-center">Sub slot</th>
												<th class="width_15 text-center">Sailing Date</th>
												<th class="width_7 text-center">POL</th>
												<th class="width_7 text-center">POD</th>
												<th class="width_15 text-center">M-20</th>
												<th class="width_7 text-center">M-40</th>
												<th class="width_7 text-center">M-45</th>
												<th class="width_7 text-center">D-20</th>
												<th class="width_7 text-center">D-40</th>
												<th class="width_7 text-center">D-45</th>
												<th class="width_7 text-center">R-20</th>
												<th class="width_7 text-center">R-40</th>
												<th class="width_7 text-center">IMCO-20</th>
												<th class="width_7 text-center">IMCO-40</th>
												<th class="width_7 text-center">IMCO20 5.1</th>
												<th class="width_7 text-center">IMCO40 5.1</th>
												<th class="width_7 text-center">FLEXI-20</th>
												<th class="width_7 text-center">FLEXI-40</th>
												<th class="width_7 text-center">Total Teus</th>
												<th class="width_7 text-center">Total Tons</th>
												<th class="width_7 text-center">OOG SLOT LOSS</th>
												<th class="width_7 text-center">Remarks</th>
											</tr>
										</thead>

										<tbody class="dataTables-Main-Body">
											<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
												ng-repeat="objLoadingSummary in displayedCollection3">
												<td>{{objLoadingSummary.vessel}}</td>
												<td>{{objLoadingSummary.voyageid}}</td>
												<td>{{objLoadingSummary.sectorid}}</td>
												<td>{{objLoadingSummary.subslot}}</td>
												<td>{{objLoadingSummary.dfsailingdate}}</td>
												<td>{{objLoadingSummary.pol}}</td>
												<td>{{objLoadingSummary.pod}}</td>
												<td>{{objLoadingSummary.m20}}</td>
												<td>{{objLoadingSummary.m40}}</td>
												<td>{{objLoadingSummary.m45}}</td>
												<td>{{objLoadingSummary.d20}}</td>
												<td>{{objLoadingSummary.d40}}</td>
												<td>{{objLoadingSummary.d45}}</td>
												<td>{{objLoadingSummary.r20}}</td>
												<td>{{objLoadingSummary.r40}}</td>
												<td>{{objLoadingSummary.imco_20}}</td>
												<td>{{objLoadingSummary.imco_40}}</td>
												<td>{{objLoadingSummary.imco51_20}}</td>
												<td>{{objLoadingSummary.imco51_40}}</td>
												<td>{{objLoadingSummary.flexi_20}}</td>
												<td>{{objLoadingSummary.flexi_40}}</td>
												<td>{{objLoadingSummary.loadteus}}</td>
												<td>{{objLoadingSummary.loadtons}}</td>
												<td>{{objLoadingSummary.slotLoss}}</td>
												<td>{{objLoadingSummary.remarks}}</td>
											</tr>
											<tr x-ng-show="showEmptyLabel">
												<td colspan="6" class="text-center">No Records Found</td>
											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>

						<div class="row book-widget-row" style="padding-left: 1%;padding-top: 10px;">
							<div class="col-sm-9 col-md-9 col-lg-10">
								<fieldset>
									<div class="form-group form-group-label-left">
										<label class="col-md-1 control-label" style="padding: 29px;width: fit-content;background-color: #42a5f5;margin-top: 3px;color: #fff;
											font-family: system-ui;-webkit-font-smoothing: antialiased;font-weight: 650;">DF Invoice</label>
										<div class="panel panel-default panel-default-list"
											st-table="dfInvCollection" st-safe-src="dfInvList3">

											<div class="panel-body padding-0">
												<div class="table-responsive ">
													<table id="dt_basic"
														class="table table-striped table-bordered table-hover dataTable no-footer"
														width="100" role="grid" aria-describedby="dt_basic_info">
														<thead class="dataTables-Main-Head">
															<tr>
																<th class="width_7 text-center">Quotation No</th>
																<th class="width_7 text-center">Invoice No</th>
																<th class="width_7 text-center">Invoice Date</th>
																<th class="width_7 text-center">Invoice Amount</th>
																<th class="width_7 text-center">Provision Amount</th>
																<th class="width_7 text-center">Reference Number</th>
															</tr>
														</thead>

														<tbody class="dataTables-Main-Body">
															<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																ng-repeat="(trIndex, row) in dfInvList3">
																<td class="width_7 text-center">{{row.quotation_no}}</td>
																<td class="width_7 text-center">{{row.invoice_no}}</td>
																<td class="width_7 text-center">{{row.invoiceDt}}</td>
																<td class="width_7 text-center">{{row.inv_amount}}</td>
																<td
																	ng-if="row.inv_amount == 0 && row.prov_amount > 0 && (row.jv_number == '' || row.jv_number == '-' || row.jv_number == 'null')"><input
																	type="text" class="form-control text-right"
																	name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																	ng-model="row.prov_amount" /></td>
																<td
																	ng-if="row.prov_amount > 0 && row.jv_number != '' && row.jv_number != '-'"><input
																	type="text" class="form-control text-right"
																	name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																	ng-model="row.prov_amount" disabled="true" /></td>
																<td ng-if="row.inv_amount > 0">{{row.prov_amount}}</td>
																<td class="width_7 text-center">{{row.jv_number}}</td>
															</tr>
															<tr x-ng-show="showEmptyLabel">
																<td colspan="6" class="text-center">No Records
																	Found</td>
															</tr>
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
									<div class="form-group form-group-label-left">
										<div>
											<label class="col-md-1 control-label" style="padding: 29px;width: fit-content;background-color: #42a5f5;margin-top: 3px;color: #fff;
											font-family: system-ui;-webkit-font-smoothing: antialiased;font-weight: 650;">Excess Invoice</label>
										</div>
										<div class="panel panel-default panel-default-list"
											st-table="dfExInvCollection" st-safe-src="dfExInvList3">

											<div class="panel-body padding-0">
												<div class="table-responsive ">
													<table id="dt_basic"
														class="table table-striped table-bordered table-hover dataTable no-footer"
														width="100%" role="grid" aria-describedby="dt_basic_info">
														<thead class="dataTables-Main-Head">
															<tr>
																<th class="width_7 text-center">Excess Quote</th>
																<th class="width_7 text-center">Provision Amount</th>
																<th class="width_7 text-center">Reference Number</th>
															</tr>
														</thead>
														<tbody class="dataTables-Main-Body">
															<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																ng-repeat="(trIndex, row) in dfExInvList3">
																<td class="width_7 text-center">{{row.quotation_no}}</td>
																<td ng-if="row.exc_jv_number == '' || row.exc_jv_number == '-' || row.exc_jv_number == 'null'"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" /></td>
																	<td ng-if="row.exc_jv_number != '-' && row.exc_jv_number != ''"><input
																		type="text" class="form-control text-right"
																		name="prAmt{{trIndex}}" id="prAmt{{trIndex}}"
																		ng-model="row.prov_amount" disabled="true" /></td>
																<td class="width_7 text-center">{{row.exc_jv_number}}</td>
															</tr>
															<tr x-ng-show="showEmptyLabel">
																<td colspan="6" class="text-center">No Records
																	Found</td>
															</tr>
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
								</fieldset>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="padding-left: 110%; margin-top: -10%; display: flex; flex-direction: column-reverse; flex-wrap: wrap; align-items: center;">
									<button id="exportXl3" type="button"
										class="btn btn-success btn-m"
										ng-click="export(viewData,portlist4)">Excess Report</button>
									<a id="excelExportDF3" style="display: none"
										ng-href={{viewData.filePath}} download={{viewData.fileName}}></a>
									<button class="btn btn-primary" ng-if="temp3"
										ng-click="openDatePopup(4,viewData,portlist4)">
										Submit</button>
								</div>
<!-- FOURTH SET END -->
							</div>
						</div>
					</div>
				</div>
				</div>
			</form>
		</div>
	</div>
</div>
<script type="text/ng-template" id="estimateacctposting">  
 <div class="wrapper-md">
  <div class="panel-body float-right padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date</legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;">*</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="poplist.jvDate" placeholder='dd/mm/yyyy' />
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
</div>
</div>
  </script>