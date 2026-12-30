<style>

.table {
    width: 150%;
    max-width: 150%;
    margin-bottom: 20px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">

					<form class="form-horizontal" name="salesRptWithAvg">

						<div class="row book-widget-row">
							<div class="col-md-12 col-lg-12 col-sm-12">
								<div class="form-group">
									<div class="col-sm-3 col-md-3 col-lg-3">
										<div class="form-group">
											<label class="col-md-5 control-label"
												style="text-align: right;">Sector</label>
											<div class="col-md-5">
												<!-- <selectivity list="lsectorList"
													property="vesselUtil.sectorId"></selectivity> -->
													<select id="sec_id" multiple="multiple" name="sector"
													ng-model="vesselUtil.sectorli"
													ng-options="option.text for option in lsectorList"
													data-dropdownmultiselect>
													<option data-ng-repeat="option in lsectorList"
														value="{{getpolId(option)}}"
														data-ng-bind-template="{{option.sectorId}}"></option>
												</select>
											</div>
										</div>
									</div>
									<div class="col-sm-3 col-md-3 col-lg-3">
										<!-- <div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Vessel</label>
								<div class="col-md-5">
									<selectivity list="lVesselList" property="vesselUtil.vesselId"></selectivity>
								</div>
							</div> -->
										<div class="form-group">
											<label class="col-md-5 control-label"
												style="text-align: right;">Vessel<span
												style="color: red;">*</span></label>
											<div class="col-md-5">
												<select id="ves_id" multiple="multiple" name="vessel"
													ng-model="vesselUtil.vesselli"
													ng-options="option.text for option in lVesselListNew"
													data-dropdownmultiselect>
													<option data-ng-repeat="option in lVesselListNew"
														value="{{getpolId(option)}}"
														data-ng-bind-template="{{option.vessel}}"></option>
												</select>
											</div>
										</div>
									</div>
									<div class="col-sm-3 col-md-3 col-lg-3">
										<!-- <div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Voyage</label>
								<div class="col-md-5">
									<selectivity list="lVoyageList" property="vesselUtil.voyageId"></selectivity>
								</div>
							</div> -->
										<div class="form-group">
											<label class="col-md-5 control-label"
												style="text-align: right;">Voyage<span
												style="color: red;">*</span></label>
											<div class="col-md-5">
												<select id="voy_id" multiple="multiple" name="voyage"
													ng-model="vesselUtil.voyageli"
													ng-options="option.text for option in lVoyageListNew"
													data-dropdownmultiselect>
													<option data-ng-repeat="option in lVoyageListNew"
														value="{{getpolId(option)}}"
														data-ng-bind-template="{{option.voyage}}"></option>
												</select>
											</div>
										</div>
									</div>
									<div class="col-sm-3 col-md-3 col-lg-3">
										<div class="form-group">
											<label class="col-md-5 control-label"
												style="text-align: right;">Slot</label>
											<div class="col-md-5">
												<selectivity list="lslotList" property="vesselUtil.slotId"></selectivity>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label"> Port </label>
											<div class="col-md-5">
												<selectivity list="polList" property="vesselUtil.port"
													id="portCode" name="portCode" ng-model="vesselUtil.port"></selectivity>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
									<button class="btn btn-primary" ng-click="getList(vesselUtil)">
										<i class="fa fa-search"> </i>View report
									</button>
									<button class="btn btn-primary" id="BTLExport"
										style="background-color: darkgreen !important;"
										ng-click="newExportExcel(vesselUtil)">
										<i class="fa fa-download"> </i>Export to Excel
									</button>
									<!-- <a id="excelExport" style="display: none"
										ng-href={{vesselUtil.filePath}} download={{vesselUtil.fileName}}></a> -->
									<button class="btn btn-info" type="reset"
										class="btn btn-primary" ng-click="formreset()">
										<i class="fa fa-undo"> </i>Reset
									</button>
								</div>
							</div>
						</div>
						<br> <br>
						<div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
							<div class="table-responsive ">
								<table id="dt_basic"
									class="table table-striped table-bordered table-hover dataTable no-footer"
									role="grid" aria-describedby="dt_basic_info">
									<thead class="dataTables-Main-Head">
										<tr>
											<th class="width_1"><label class="i-checks m-b-none">
													<input type="checkbox" name="post[]"> <i></i>
											</label></th>
											<th class="sorting width_8" style="text-align: left;" st-sort="sector">Sector</th>
											<th class="sorting width_5" style="text-align: left;" st-sort="vessel">Vessel</th>
											<th class="sorting width_10" style="text-align: left;" st-sort="voyage">Voyage</th>
											<th class="sorting width_10" style="text-align: left;" st-sort="voyage">port rotation</th>
											<th class="sorting width_5" style="text-align: left;" st-sort="port">Port</th>
											<th class="sorting width_5" style="text-align: left;" st-sort="slot">Slot</th>
											<!-- <th class="sorting width_5" st-sort="robteus">ROB TEU</th>
											<th class="sorting width_5" st-sort="robwgt">ROB Weight</th> -->
											<th class="sorting width_5" style="text-align: right;" st-sort="vslalloc">Vessel
												TEU Allocation</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="vslwgt">Vessel
												Weight Allocation</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="dftotteus">DF TEU
												Allocation</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="dftotweight">DF
												Weight Allocation</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totload">Total NON DF TEU</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totloadwgt">Total NON DF Weight</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="nondfbalload">Total DF TEU</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="nondfbalwgt">Total DF Weight</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="nondfload">Non DF
												TEU</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="nondfloadwgt">Non
												DF Weight</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="dfload">DF TEU</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="dfloadwgt">DF
												Weight</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totrob">BTL With DF</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totbtl">BTL With DF Wgt.</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totrob">BTL Underutilized TEU</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totbtl">BTL Underutilized Wgt.</th>	
											<th class="sorting width_5" style="text-align: right;" st-sort="totload">Total Reefer Allocation</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totloadwgt">Total Imco Allocation</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totload">Reefer Loaded</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totloadwgt">Imco Loaded</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totload">BTL Reefer</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totloadwgt">BTL Imco</th>
											<th class="sorting width_5" style="text-align: right;" st-sort="totloadwgt">Last Modified</th>
										</tr>
									</thead>
									<tbody style="border: groove;">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="objItem in displayedCollection">
											<td class=""><label class="i-checks m-b-none"> <input
													type="checkbox" name="post[]"> <i></i>
											</label></td>
											<td style="text-align: left;" >{{objItem.sector}}</td>
											<td style="text-align: left;" >{{objItem.vessel}}</td>
											<td style="text-align: left;" >{{objItem.voyage}}</td>
											<td style="text-align: left;" >{{objItem.port_rotation}}</td>
											<td style="text-align: left;" >{{objItem.polseq}} - {{objItem.pol}}</td>
											<td style="text-align: left;" >{{objItem.slot}}</td>
											<!-- <td>{{objItem.robteus}}</td>
											<td>{{objItem.robwgt}}</td> -->
											<td style="text-align: right;" >{{objItem.vslalloc}}</td>
											<td style="text-align: right;" >{{objItem.vslwgt}}</td>
											<td style="text-align: right;" >{{objItem.dftotteus}}</td>
											<td style="text-align: right;" >{{objItem.dftotweight}}</td>
											<td style="text-align: right;" >{{objItem.totload}}</td>
											<td style="text-align: right;" >{{objItem.totloadwgt}}</td>
											<td style="text-align: right;" >{{objItem.dftotload}}</td>
											<td style="text-align: right;" >{{objItem.dftotloadwgt}}</td>
											<td style="text-align: right;" >{{objItem.nondfload}}</td>
											<td style="text-align: right;" >{{objItem.nondfloadwgt}}</td>
											<td style="text-align: right;" >{{objItem.dfload}}</td>
											<td style="text-align: right;" >{{objItem.dfloadwgt}}</td>
											<td style="text-align: right;" >{{objItem.baldfload}}</td>
											<td style="text-align: right;" >{{objItem.baldfwgt}}</td>
											<td style="text-align: right;" >{{objItem.balload}}</td>
											<td style="text-align: right;" >{{objItem.balwgt}}</td>
											<td style="text-align: right;" >{{objItem.total_reefer}}</td>
											<td style="text-align: right;" >{{objItem.total_imco}}</td>
											<td style="text-align: right;" >{{objItem.reefer}}</td>
											<td style="text-align: right;" >{{objItem.imco}}</td>
											<td style="text-align: right;" >{{objItem.btlreefer}}</td>
											<td style="text-align: right;" >{{objItem.btlimco}}</td>
											<td style="text-align: right;" >{{objItem.lst_mdfy}}</td>
											
										</tr>
									</tbody>
								</table>
							</div>
							<footer class="panel-footer panel-footer-list">
								<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
							</footer>
						</div>
					</form>

				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>