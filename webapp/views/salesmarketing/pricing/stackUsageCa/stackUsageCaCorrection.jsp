<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 11px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 12px;
}

.width_55 {
	width: 55px;
}

.selectivity-input {
	display: inline-block;
	width: 90px !important;
}

.scrollableContainer {
	height: 400px !important;
	position: relative;
	padding-top: 35px;
	overflow: hidden;
}

.partial-approved {
	background: #edba44 !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Sales</a></li>
				<li><a>Stack</a></li>
				<li><a>Stack Correction </a></li>
				<li data-ng-if="requestCa"><a> Request</a></li>
				<li data-ng-if="!requestCa"><a> Approve</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<section id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="stackUsageCorrectionForm"
								novalidate>
								<div class="row" data-ng-if="!stackCa.request">
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">Stack Usage Id</label>
												<div class="col-md-7">
													<label class="padding-left-10 control-label">{{stackCa.stackUsageId}}</label>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">Customer</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{stackCa.customer}}</label>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">Voyage</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{stackCa.voyage}}</label>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">POL</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{stackCa.pol}}</label>
												</div>
											</div>
										</div>
									</div>
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-12 col-lg-12">
											<div class="col-sm-12 col-md-3 col-lg-3">
												<div class="form-group">
													<label class="col-md-5 control-label">POD</label>
													<div class="col-md-7">
														<label class="col-md-15 control-label text-left">{{stackCa.pod}}</label>
													</div>
												</div>
											</div>
											<div class="col-sm-12 col-md-3 col-lg-3">
												<div class="form-group">
													<label class="col-md-5 control-label">FPOD</label>
													<div class="col-md-7">
														<label class="col-md-15 control-label text-left">{{stackCa.fpod}}</label>
													</div>
												</div>
											</div>
											<div class="col-sm-12 col-md-3 col-lg-3">
												<div class="form-group">
													<label class="col-md-5 control-label">Discharge
														Date</label>
													<div class="col-md-7">
														<label class="control-label">{{stackCa.dischargeDt}}</label>
													</div>
												</div>
											</div>
											<div class="col-sm-12 col-md-3 col-lg-3">
												<div class="form-group">
													<label class="col-md-5 control-label">Reason</label>
													<div class="col-md-7">
														<textarea type="text" id="reasonCa" name="reasonCa"
															class="form-control input-sm width_55"
															data-ng-model="stackCa.reason"></textarea>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
								<div class="row" data-ng-if="requestCa">
									<div
										class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
										<div class="widget-body no-padding ">
											<div class="table-responsive ">
												<table id="dt_basic"
													class="table table-striped table-bordered table-hover dataTable no-footer">
													<thead class="dataTables-Main-Head">
														<tr>
															<!-- 															<th class="width_5"><label class="i-checks m-b-none"> -->
															<!-- 																	<input type="checkbox" data-ng-model="globalCheck" -->
															<!-- 																	data-ng-click="globalCheckBox(globalCheck)"> <i></i> -->
															<!-- 															</label></th> -->
															<th class="width_1">S.No</th>
															<th class="width_1"></th>
															<th class="width_4 text-center">Container No.</th>
															<th class="width_4 text-center">Check Digit</th>
															<th class="width_4 text-center">ISO Code</th>
															<th class="width_4 text-center">Designation</th>
															<th class="width_4 text-center">MLO</th>
															<th class="width_4 text-center">Stowage</th>
															<th class="width_4 text-center">Seal No.</th>
															<th class="width_4 text-center">Cont Code</th>
															<th class="width_4 text-center">Origin Port</th>
															<th class="width_1 text-center">Load Port</th>
															<th class="width_1 text-center">POT1</th>
															<th class="width_1 text-center">POT2</th>
															<th class="width_1 text-center">POT3</th>
															<th class="width_1 text-center">Destination Port</th>
															<th class="width_1 text-center">Consignee</th>
															<th class="width_1 text-center">Total Weight</th>
															<th class="width_1 text-center">Imco</th>
															<th class="width_1 text-center">UNNO</th>
															<th class="width_1 text-center">Imco_2</th>
															<th class="width_1 text-center">UNNO_2</th>
															<th class="width_1 text-center">Imco_3</th>
															<th class="width_1 text-center">UNNO_3</th>
															<th class="width_1 text-center">Refer Temp.</th>
															<th class="width_1 text-center">Unit Of Temp.</th>
															<th class="width_1 text-center">OOG Indicator</th>
															<th class="width_1 text-center">Over Height(cms)</th>
															<th class="width_1 text-center">Over Width
																Right(cms)</th>
															<th class="width_1 text-center">Over Width Left(cms)</th>
															<th class="width_1 text-center">Over Length
																Front(cms)</th>
															<th class="width_1 text-center">Over Length
																Back(cms)</th>
															<th class="width_1 text-center">BL</th>
															<th class="width_5 text-center">Shipper Name</th>
															<th class="width_1 text-center">Shipper Address</th>
															<th class="width_1 text-center">Consignee Name</th>
															<th class="width_1 text-center">Consignee Address</th>
															<th class="width_1 text-center">Notify Name</th>
															<th class="width_1 text-center">Notify Address</th>
															<th class="width_1 text-center">Mrk & Nmbrs</th>
															<th class="width_1 text-center">Commodity
																Description</th>
															<th class="width_1 text-center">Tare Wght</th>
															<th class="width_1 text-center">Size</th>
															<th class="width_1 text-center">Crg Consgn. Wgt</th>
															<th class="width_1 text-center">Agent Voy. Code</th>
															<th class="width_1 text-center">Agent Code</th>
															<th class="width_3 text-center">Port Of Discharge</th>
															<th class="width_4 text-center">Exp. Arrival Date</th>
															<th class="width_4 text-center">Rotation No.</th>
															<th class="width_4 text-center">Mess Type</th>
															<th class="width_4 text-center">No. Of Installment</th>
															<th class="width_4 text-center">Remarks</th>
															<th class="width_4 text-center">Line Code</th>
															<th class="width_4 text-center">Subslot</th>
															<th class="width_4 text-center">Payer</th>
															<th class="width_4 text-center">THC Payer</th>
															<th class="width_4 text-center">MRN No.</th>
															<th class="width_4 text-center">Ack No.</th>
															<th class="width_4 text-center">Stack Usage Type</th>
															<!-- 															<th class="width_4 text-center">Activity Type</th> -->
															<th class="width_4 text-center">Agent Name</th>
															<th class="width_4 text-center">Contact</th>
															<th class="width_4 text-center">Agent Email</th>
															<th class="width_4 text-center">Reason</th>
														</tr>

													</thead>
													<tbody
														data-ng-repeat="(tIndex, objLoadingSummary) in stackCorrectionList">
														<tr>
															<!-- 															<td><label class="i-checks m-b-none"> <input -->
															<!-- 																	type="checkbox" -->
															<!-- 																	data-ng-model="objLoadingSummary.select"> <i></i> -->
															<!-- 															</label> </td> -->
															<td class="">{{ tIndex+1}}</td>
															<td class=""></td>
															<!-- 															<td> -->
															<!-- 																<div class="checkbox"> -->
															<!-- 																	<span data-ng-if="objLoadingSummary.reference === 'B'"> -->
															<!-- 																		<label class="i-checks"> <input -->
															<!-- 																			type="checkbox" -->
															<!-- 																			data-ng-model="objLoadingSummary.defaultcheckBoxId" -->
															<!-- 																			data-ng-click="globalCheckBox1(objLoadingSummary.defaultcheckBoxId,0,objLoadingSummary.loadingId,'')"> -->
															<!-- 																			<i></i> -->
															<!-- 																	</label> <i class="glyphicon glyphicon-plus" -->
															<!-- 																		data-ng-click="loadSubList(tIndex)"></i> -->
															<!-- 																	</span> -->
															<!-- 																</div> <span >-</span> -->
															<!-- 															</td> -->
															<td class="w-s-no padding-top-10 padding-left-5">{{objLoadingSummary.container_no}}
															</td>
															<td class="w-s-no padding-top-10 padding-left-5">{{objLoadingSummary.check_digit}}</td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.iso_code}} </span></td>
															<td class="w-s-no"><span
																class="padding-top-10 padding-left-10">{{objLoadingSummary.designation}}
															</span></td>
															<td class="w-s-no"><span
																class="padding-top-10 padding-left-10">{{objLoadingSummary.mlo}}
															</span></td>
															<td class="w-s-no"><span
																class="padding-top-10 padding-left-10">{{objLoadingSummary.stowage}}
															</span></td>
															<td><span class="padding-top-10 padding-left-10">{{objLoadingSummary.seal_no}}
															</span></td>
															<td><span class="padding-top-10 padding-left-10">{{objLoadingSummary.cont_code}}
															</span></td>
															<td><span class="padding-top-10 padding-left-10">{{objLoadingSummary.origin_port}}
															</span></td>
															<td><span
																class="padding-top-10 padding-left-10 text-left">{{objLoadingSummary.load_port}}
															</span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.pot1}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.pot2}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.pot3}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.distination_port}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.consignee}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.total_weight}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.imco}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.unno}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.imco_code_2}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.unno_2}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.imco_code_3}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.unno_3}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.reefer_set_temp}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.unit_of_temp}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.out_of_guage_ind}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.over_height}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.over_width_right}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.over_width_left}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.over_length_front}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.over_length_back}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.bill_of_loading}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.shipper_name}} </span></td>

															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.shipper_adddress}} </span></td>

															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.consignee_name}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.consignee_address}} </span></td>


															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.norify_name}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.notify_address}} </span></td>

															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.masrks_numer}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.commodity_desc}} </span></td>
															<td><span class="padding-top-10 padding-left-10">
																	{{objLoadingSummary.tare_weight}} </span></td>
															<td><span class="padding-top-10 padding-left-10">{{objLoadingSummary.size_type}}
															</span></td>
															<td><span class="padding-top-10 padding-left-10">{{objLoadingSummary.cargo_consign_weiht}}
															</span></td>
															<td><span class="padding-top-10 padding-left-10">{{objLoadingSummary.agent_voyage_number}}
															</span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.voyage_agent_code}} </span></td>
															<td><span
																class="padding-top-10 padding-left-10 padding-left-10">
																	{{objLoadingSummary.port_code_dis}} </span></td>
															<td><span
																class="padding-top-10 padding-left-10 padding-left-10">
																	{{objLoadingSummary.exp_arrive_date}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.rotation_number}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.mess_type}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.no_of_instalment}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.remarks}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.line_code}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.sub_slot}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.payer_id}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.ts_thc_payer}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.mrn_No}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.acknowledge}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.stackusgtype}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.agent_name}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.contact}} </span></td>
															<td><span class='padding-top-10 padding-left-10'>
																	{{objLoadingSummary.agent_email}} </span></td>
															<td></td>
														</tr>

														<tr
															data-ng-repeat="(trIndex, objSubLoadingSummaryCa) in objLoadingSummary.subTdlCaList">
															<td></td>
															<td><i class="glyphicon glyphicon-trash"
																data-ng-click="deleteSubList(tIndex,trIndex)"></i></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.container_no">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.check_digit">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.iso_code">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.designation">
															</td>
															<td><selectivity list="mloList"
																	property="objSubLoadingSummaryCa.mloId" name="mlo"></selectivity>
<!-- 																<input type="text" -->
<!-- 																class="form-control input-sm width_55" -->
<!-- 																data-ng-model="objSubLoadingSummaryCa.mloId"> -->
																</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.stowage">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.seal_no">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.cont_code">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.origin_port">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.load_port">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.pot1"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.pot2"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.pot3"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.distination_port">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.consignee">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.total_weight">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.imco"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.unno"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.imco_code_2">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.unno_2"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.imco_code_3">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.unno_3"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.reefer_set_temp">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.unit_of_temp">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.out_of_guage_ind">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_height">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_width_right">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_width_left">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_length_front">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_length_back">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.bill_of_loading">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.shipper_name">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.cshipper_adddress">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.consignee_name">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.consignee_address">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.norify_name">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.notify_address">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.masrks_numer">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.commodity_desc">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.tare_weight">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.size_type">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.cargo_consign_weiht">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.agent_voyage_number">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.voyage_agent_code">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.port_code_dis">
															</td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.exp_arrive_date"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.rotation_number"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.mess_type"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.no_of_instalment"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.remarks"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.line_code"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.sub_slot"></td>
															<td>
															<selectivity list="payerList"
																	property="objSubLoadingSummaryCa.payerCode" name="payer"></selectivity>
<!-- 															<input type="text" class="form-control input-sm" -->
<!-- 																style="width: 250px" -->
<!-- 																data-ng-model="objSubLoadingSummaryCa.payerCode"> -->
																</td>
															<td>
															<selectivity list="payerList"
																	property="objSubLoadingSummaryCa.thcPayerCode" name="thcPayer"></selectivity>
<!-- 															<input type="text" class="form-control input-sm" -->
<!-- 																style="width: 250px" -->
<!-- 																data-ng-model="objSubLoadingSummaryCa.thcPayerCode"> -->
																</td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.mrn_No"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.acknowledge"></td>
															<td><select
																ng-model="objSubLoadingSummaryCa.stackusgtype" data-ng-change="checkfield(objSubLoadingSummaryCa.stackusgtype)"
																class="form-control" style="width: 150px">
																	<option value="FULL">FULL</option>
																	<option value="ONE SIDE ACTIVITY">One Side
																		Activity</option>
																	<option value="NOT LANDED CONTAINERS">Not
																		Landed Containers</option>
															</select> <!-- 															<input type="text" class="form-control input-sm" -->
																<!-- 																style="width: 250px" --> <!-- 																data-ng-model="objSubLoadingSummaryCa.stackusgtype"> -->
															</td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.agent_name"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.contact"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.agent_email"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.reason"></td>
														</tr>

													</tbody>
												</table>
											</div>
										</div>
									</div>
								</div>
								<div class="row" data-ng-if="!requestCa">
									<div class=" jarvis-content col-sm-12 col-md-12 col-lg-12">
										<div class="widget-body no-padding ">

											<div class="table-responsive ">
												<table id="dt_basic"
													class="table table-striped table-bordered table-hover dataTable no-footer">
													<thead class="dataTables-Main-Head">
														<tr>
															<!-- 															<th class="width_5"><label class="i-checks m-b-none"> -->
															<!-- 																	<input type="checkbox" data-ng-model="globalCheck" -->
															<!-- 																	data-ng-click="globalCheckBox(globalCheck)"> <i></i> -->
															<!-- 															</label></th> -->
															<th class="width_1">S.No</th>
															<th class="width_1"></th>
															<th class="width_4 text-center">Container No.</th>
															<th class="width_4 text-center">Check Digit</th>
															<th class="width_4 text-center">ISO Code</th>
															<th class="width_4 text-center">Designation</th>
															<th class="width_4 text-center">MLO</th>
															<th class="width_4 text-center">Stowage</th>
															<th class="width_4 text-center">Seal No.</th>
															<th class="width_4 text-center">Cont Code</th>
															<th class="width_4 text-center">Origin Port</th>
															<th class="width_1 text-center">Load Port</th>
															<th class="width_1 text-center">POT1</th>
															<th class="width_1 text-center">POT2</th>
															<th class="width_1 text-center">POT3</th>
															<th class="width_1 text-center">Destination Port</th>
															<th class="width_1 text-center">Consignee</th>
															<th class="width_1 text-center">Total Weight</th>
															<th class="width_1 text-center">Imco</th>
															<th class="width_1 text-center">UNNO</th>
															<th class="width_1 text-center">Imco_2</th>
															<th class="width_1 text-center">UNNO_2</th>
															<th class="width_1 text-center">Imco_3</th>
															<th class="width_1 text-center">UNNO_3</th>
															<th class="width_1 text-center">Refer Temp.</th>
															<th class="width_1 text-center">Unit Of Temp.</th>
															<th class="width_1 text-center">OOG Indicator</th>
															<th class="width_1 text-center">Over Height(cms)</th>
															<th class="width_1 text-center">Over Width
																Right(cms)</th>
															<th class="width_1 text-center">Over Width Left(cms)</th>
															<th class="width_1 text-center">Over Length
																Front(cms)</th>
															<th class="width_1 text-center">Over Length
																Back(cms)</th>
															<th class="width_1 text-center">BL</th>
															<th class="width_5 text-center">Shipper Name</th>
															<th class="width_1 text-center">Shipper Address</th>
															<th class="width_1 text-center">Consignee Name</th>
															<th class="width_1 text-center">Consignee Address</th>
															<th class="width_1 text-center">Notify Name</th>
															<th class="width_1 text-center">Notify Address</th>
															<th class="width_1 text-center">Mrk & Nmbrs</th>
															<th class="width_1 text-center">Commodity
																Description</th>
															<th class="width_1 text-center">Tare Wght</th>
															<th class="width_1 text-center">Size</th>
															<th class="width_1 text-center">Crg Consgn. Wgt</th>
															<th class="width_1 text-center">Agent Voy. Code</th>
															<th class="width_1 text-center">Agent Code</th>
															<th class="width_3 text-center">Port Of Discharge</th>
															<th class="width_4 text-center">Exp. Arrival Date</th>
															<th class="width_4 text-center">Rotation No.</th>
															<th class="width_4 text-center">Mess Type</th>
															<th class="width_4 text-center">No. Of Installment</th>
															<th class="width_4 text-center">Remarks</th>
															<th class="width_4 text-center">Line Code</th>
															<th class="width_4 text-center">Subslot</th>
															<th class="width_4 text-center">Payer</th>
															<th class="width_4 text-center">THC Payer</th>
															<th class="width_4 text-center">MRN No.</th>
															<th class="width_4 text-center">Ack No.</th>
															<th class="width_4 text-center">Stack Usage Type</th>
															<!-- 															<th class="width_4 text-center">Activity Type</th> -->
															<th class="width_4 text-center">Agent Name</th>
															<th class="width_4 text-center">Contact</th>
															<th class="width_4 text-center">Agent Email</th>
															<th class="width_7 text-center">Reason</th>
														</tr>
													</thead>
													<tbody>
														<tr
															data-ng-repeat="(trIndex, objSubLoadingSummaryCa) in stackCorrectionList">
															<td></td>
															<td></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.container_no">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.check_digit">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.iso_code">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.designation">
															</td>
															<td>
															<selectivity list="mloList"
																	property="objSubLoadingSummaryCa.mloId" name="mlo"></selectivity>
<!-- 															<input type="text" -->
<!-- 																class="form-control input-sm width_55" -->
<!-- 																data-ng-model="objSubLoadingSummaryCa.mloId"> -->
																</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.stowage">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.seal_no">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.cont_code">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.origin_port">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.load_port">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.pot1"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.pot2"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.pot3"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.distination_port">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.consignee">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.total_weight">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.imco"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.unno"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.imco_code_2">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.unno_2"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.imco_code_3">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.unno_3"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.reefer_set_temp">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.unit_of_temp">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.out_of_guage_ind">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_height">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_width_right">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_width_left">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_length_front">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.over_length_back">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.bill_of_loading">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.shipper_name">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.cshipper_adddress">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.consignee_name">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.consignee_address">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.norify_name">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.notify_address">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.masrks_numer">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.commodity_desc">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.tare_weight">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.size_type">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.cargo_consign_weiht">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.agent_voyage_number">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.voyage_agent_code">
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.port_code_dis">
															</td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.exp_arrive_date"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.rotation_number"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.mess_type"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.no_of_instalment"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.remarks"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.line_code"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.sub_slot"></td>
																<td>
															<selectivity list="payerList"
																	property="objSubLoadingSummaryCa.payer_id" name="payer"></selectivity>
<!-- 															<input type="text" class="form-control input-sm" -->
<!-- 																style="width: 250px" -->
<!-- 																data-ng-model="objSubLoadingSummaryCa.payerCode"> -->
																</td>
															<td>
															<selectivity list="payerList"
																	property="objSubLoadingSummaryCa.ts_thc_payer" name="thcPayer"></selectivity>
<!-- 															<input type="text" class="form-control input-sm" -->
<!-- 																style="width: 250px" -->
<!-- 																data-ng-model="objSubLoadingSummaryCa.thcPayerCode"> -->
																</td>
<!-- 															<td><input type="text" class="form-control input-sm" -->
<!-- 																style="width: 250px" -->
<!-- 																data-ng-model="objSubLoadingSummaryCa.payer_id"></td> -->
<!-- 															<td><input type="text" class="form-control input-sm" -->
<!-- 																style="width: 250px" -->
<!-- 																data-ng-model="objSubLoadingSummaryCa.ts_thc_payer"></td> -->
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.mrn_No"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.acknowledge"></td>
															<td><select
																ng-model="objSubLoadingSummaryCa.stackusgtype"  data-ng-change="checkfield(objSubLoadingSummaryCa.stackusgtype)"
																class="form-control" style="width: 150px">
																	<option value="FULL">FULL</option>
																	<option value="ONE SIDE ACTIVITY">One Side
																		Activity</option>
																	<option value="NOT LANDED CONTAINERS">Not
																		Landed Containers</option>
															</select> <!-- 															<input type="text" class="form-control input-sm" -->
																<!-- 																style="width: 250px" --> <!-- 																data-ng-model="objSubLoadingSummaryCa.stackusgtype"> -->
															</td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.agent_name"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.contact"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.agent_email"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.reason"></td>
														</tr>

														<!-- 														<tr -->
														<!-- 															data-ng-repeat="(trIndex, objLoadingSummary) in rowCollectionApprove" -->
														<!-- 															data-ng-class="(objLoadingSummary.status === 'PA') ? 'partial-approved'  : ''"> -->
														<!-- 															<td class="">{{objLoadingSummary.index}}</td> -->
														<!-- 															<td class="padding-top-10 padding-left-5"><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	- </span> <span -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"><label -->
														<!-- 																	class="i-checks m-b-none"> <input -->
														<!-- 																		type="checkbox" -->
														<!-- 																		data-ng-model="objLoadingSummary.defaultcheckBoxId" -->
														<!-- 																		data-ng-click="globalCheckBox1(objLoadingSummary.defaultcheckBoxId,1,objLoadingSummary.correctionId,objLoadingSummary.correctionReqDtlId)"> -->
														<!-- 																		<i></i> -->
														<!-- 																</label></span></td> -->

														<!-- 															<td class="padding-top-10 padding-left-10">{{objLoadingSummary.correctionId}}</td> -->
														<!-- 															<td class="w-s-no padding-top-10 padding-left-10">{{objLoadingSummary.vessel}}</td> -->
														<!-- 															<td class="w-s-no padding-top-10 padding-left-10">{{objLoadingSummary.voyage}}</td> -->
														<!-- 															<td class="w-s-no padding-top-10 padding-left-10">{{objLoadingSummary.correctionInv}}</td> -->
														<!-- 															<td class="w-s-no padding-top-10 padding-left-10">{{objLoadingSummary.loadingId}}</td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.mloList" -->
														<!-- 																		property="objLoadingSummary.mlo" name="mlo"></selectivity> -->
														<!-- 															</span> <span data-ng-if="objLoadingSummary.reference !== 'C'" -->
														<!-- 																class='padding-left-10'>{{objLoadingSummary.mloName}} -->
														<!-- 															</span></td> -->
														<!-- 															<td class="w-s-no"><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.polList" -->
														<!-- 																		property="objLoadingSummary.pol" name="pol"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.pol}} -->
														<!-- 															</span></td> -->
														<!-- 															<td class="w-s-no"><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.podList" -->
														<!-- 																		property="objLoadingSummary.pod" name="pol"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.pod}} -->
														<!-- 															</span></td> -->
														<!-- 															<td class="w-s-no"><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.fpodList" -->
														<!-- 																		property="objLoadingSummary.fpod" name="fpod"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.fpod}} -->
														<!-- 															</span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.slotList" -->
														<!-- 																		property="objLoadingSummary.slotId" name="slotId"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.slotName}} -->
														<!-- 															</span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.subSlotList" -->
														<!-- 																		property="objLoadingSummary.subSlotId" -->
														<!-- 																		name="subSlotId"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.subSlot}} -->
														<!-- 															</span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" readonly -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.stack" -->
														<!-- 																	allow-only-numbers> <selectivity -->
														<!-- 																		list="objLoadingSummary.stackList" -->
														<!-- 																		property="objLoadingSummary.stack" name="stack"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.stack}} -->
														<!-- 															</span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"><input -->
														<!-- 																	type="text" class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.m20" -->
														<!-- 																	allow-only-numbers> </span> <span -->
														<!-- 																class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.m20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.m40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.m40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.m45" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.m45}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.d20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.d20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.d40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.d40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.d45" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.d45}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.r20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.r20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.r40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.r40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.oog20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.oog20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.oog40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.oog40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.rI20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.rI20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.rI40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.rI40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.flexi20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.flexi20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.flexi40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.flexi40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.im20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.im20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.im40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.im40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.oogslotLoss" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.oogslotLoss}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.correctionCost" -->
														<!-- 																	allow-numbers-with-decimal> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">-</span> -->
														<!-- 															</td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<select class="form-control input-sm" -->
														<!-- 																	data-ng-model="objLoadingSummary.costType" -->
														<!-- 																	style="width: 78px;"> -->
														<!-- 																		<option value="FOC">FOC</option> -->
														<!-- 																		<option value="AGENT">AGENT</option> -->
														<!-- 																</select> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">-</span> -->
														<!-- 															</td> -->

														<!-- 															<td class="padding-top-10 padding-left-10">{{ -->
														<!-- 																objLoadingSummary.m20 * 1 + objLoadingSummary.d20 * 1 + -->
														<!-- 																objLoadingSummary.r20 * 1 + objLoadingSummary.oog20 * 1 -->
														<!-- 																+ objLoadingSummary.rI20 * 1 + objLoadingSummary.flexi20 -->
														<!-- 																* 1 + objLoadingSummary.im20 * 1 + -->
														<!-- 																objLoadingSummary.oogslotLoss * 1 }}</td> -->
														<!-- 															<td class="padding-top-10 padding-left-10">{{ -->
														<!-- 																objLoadingSummary.m40 * 1 + objLoadingSummary.m45 * 1 + -->
														<!-- 																objLoadingSummary.d40 * 1 + objLoadingSummary.d45 * 1 -->
														<!-- 																+objLoadingSummary.r40 * 1 +objLoadingSummary.oog40 * 1 -->
														<!-- 																+ objLoadingSummary.rI40 * 1 + objLoadingSummary.flexi40 -->
														<!-- 																* 1 + objLoadingSummary.im40 * 1 }}</td> -->
														<!-- 															<td class="padding-top-10 padding-left-10">{{ -->
														<!-- 																(objLoadingSummary.m20 * 1 + objLoadingSummary.d20 * 1 + -->
														<!-- 																objLoadingSummary.r20 * 1 + objLoadingSummary.oog20 * 1 -->
														<!-- 																+ objLoadingSummary.rI20 * 1 + objLoadingSummary.flexi20 -->
														<!-- 																* 1 + objLoadingSummary.im20 * 1 + -->
														<!-- 																objLoadingSummary.oogslotLoss * 1 ) + -->
														<!-- 																(objLoadingSummary.m40 * 2 + objLoadingSummary.m45 * 2 + -->
														<!-- 																objLoadingSummary.d40 * 2 + objLoadingSummary.d45 * 2 -->
														<!-- 																+objLoadingSummary.r40 * 2 +objLoadingSummary.oog40 * 2 -->
														<!-- 																+ objLoadingSummary.rI40 * 2 + objLoadingSummary.flexi40 -->
														<!-- 																* 2 + objLoadingSummary.im40 * 2)}}</td> -->
														<!-- 															<td class="padding-top-10 padding-left-10"><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.weight" -->
														<!-- 																	ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.weight}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.mH40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.mH40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.dh40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.dh40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.rH40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.rH40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.dI20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.dI20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.dI40" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.dI40}} </span></td> -->

														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.dI45" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.dI45}} </span></td> -->


														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.mI20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.mI20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"><input -->
														<!-- 																	type="text" class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.mI40" -->
														<!-- 																	allow-only-numbers></span> <span -->
														<!-- 																class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.mI40}} </span></td> -->


														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.odo20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.odo20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"><input -->
														<!-- 																	type="text" class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.odo40" -->
														<!-- 																	allow-only-numbers></span> <span -->
														<!-- 																class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.odo40}} </span></td> -->

														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" -->
														<!-- 																	class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.oogi20" -->
														<!-- 																	allow-only-numbers> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.oogi20}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"><input -->
														<!-- 																	type="text" class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.oogi40" -->
														<!-- 																	allow-only-numbers></span> <span -->
														<!-- 																class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.oogi40}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"><input -->
														<!-- 																	type="text" class="form-control input-sm width_55" -->
														<!-- 																	data-ng-model="objLoadingSummary.woNumber"></span> <span -->
														<!-- 																class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.woNumber}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.specialList" -->
														<!-- 																		property="objLoadingSummary.special" name="special"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.special}} -->
														<!-- 															</span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.billingTermsList" -->
														<!-- 																		property="objLoadingSummary.billingTerms" -->
														<!-- 																		name="billingTerms"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.billingTerms}} -->
														<!-- 															</span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.shipmentList" -->
														<!-- 																		property="objLoadingSummary.shipment" name="shipment"></selectivity> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.shipment}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<selectivity list="objLoadingSummary.payerList" -->
														<!-- 																		property="objLoadingSummary.invoiceTo" -->
														<!-- 																		name="invoiceTo"></selectivity> -->
														<!-- 															</span> <span class='padding-top-10 padding-left-10' -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	{{objLoadingSummary.invoiceToName}} </span></td> -->
														<!-- 															<td><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	<input type="text" class="form-control input-sm" -->
														<!-- 																	style="width: 250px" -->
														<!-- 																	data-ng-model="objLoadingSummary.correctionremarks"> -->
														<!-- 															</span> <span class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	- </span></td> -->
														<!-- 															<td class="w-s-no"><span -->
														<!-- 																data-ng-if="objLoadingSummary.reference === 'C'"> -->
														<!-- 																	{{objLoadingSummary.correctionReason}} </span> <span -->
														<!-- 																class="padding-top-10 padding-left-10" -->
														<!-- 																data-ng-if="objLoadingSummary.reference !== 'C'"> -->
														<!-- 																	- </span></td> -->

														<!-- 														</tr> -->
													</tbody>
												</table>

											</div>
										</div>
									</div>
								</div>


								<div class="form-actions">
									<div class="row">
										<div class="col-md-12" data-ng-if="requestCa">
											<button class="btn btn-success" type="button"
												data-ng-click="correctionRequest()">
												<i class="fa fa-save"></i> Correction Request
											</button>
											<button class="btn btn-danger" data-ng-click="cancel ()"
												type="button">
												<i class="fa fa-close"></i> Back To List
											</button>
										</div>
										<div class="col-md-12" data-ng-if="!requestCa">
											<button class="btn btn-success" type="button"
												data-ng-click="correctionApprove()">
												<i class="fa fa-save"></i> Approve
											</button>
											<button class="btn btn-danger" type="button"
												data-ng-click="correctionReject()">
												<i class="fa fa-save"></i> Reject
											</button>
											<button class="btn btn-danger" data-ng-click="cancel ()"
												type="button">
												<i class="fa fa-close"></i> Back To List
											</button>
										</div>

									</div>
								</div>
							</form>
						</div>
					</article>
				</div>
			</section>
		</div>

	</div>
</div>