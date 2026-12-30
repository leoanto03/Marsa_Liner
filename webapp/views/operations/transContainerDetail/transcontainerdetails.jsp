<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tscondetaForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">OR-VESSEL</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="translo.vessel"
										id="vessel_id" ng-model="translo.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="tscondetaForm"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">FROM DT</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="fromdateDate">
										<input type="text" class="form-control input-sm"
											name="fromdate" id="fromdate" ng-model="translo.fromdate"
											placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">OR-VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="translo.voyage"
										id="voyage_id" ng-model="translo.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="tscondetaForm"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">TO DT</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="todateDate">
										<input type="text" class="form-control input-sm" name="todate"
											id="todate" ng-model="translo.todate"
											placeholder='dd/mm/yyyy' friendly-name="TO DATE"
											validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">POT</label>
								<div class="col-md-7">
									<selectivity list="portList" property="translo.port"
										id="port_id" ng-model="translo.port" name="port_id"
										validation="required" friendly-name="PORT"
										form-name="tscondetaForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button"
											ng-click="submit()">
											<i class="fa fa-save"></i> Submit
										</button>
										<button class="btn btn-info" type="reset">
											<i class="fa fa-close"></i> Reset
										</button>
                                                 <button  class="btn btn-primary"
                                        id="exportXl"   data-ng-click="excel(rowCollection);"
                                        type="button">
                                        <i class="fa fa-print"></i> Export Excel
                                        </button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
	
		</div>
		<div class="panel-body " st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="widget-body no-padding ">
				<div class="table-responsive ">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_12" st-sort="port">ROTATION</th>
								<th class="width_12" st-sort="pod">POT</th>								
								<th class="width_12" st-sort="dischargeDT">DISCHARGE DT</th>
                                <th class="width_12" st-sort="dischargeDT">Loading DT</th>
								<th class="width_12" st-sort="containerNo">CONTAINER NO</th>
								<th class="width_12" st-sort="customer">CUSTOMER</th>
								<th class="width_12" st-sort="exvoyage">CR VOYAGE</th>
								<th class="width_12" st-sort="exvoyage">EXVOYAGE</th>

								<th class="width_12" st-sort="noofday">NO OF DAYS</th>
							</tr>
						</thead>
						<tbody ng-repeat="data in displayedCollection ">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
								<td class="width_12"><span tooltip="{{data.rotation}}"
									class="tool-tip-span"> {{data.rotation}}</span></td>
								<td class="width_12"><span tooltip="{{data.pod}}"
									class="tool-tip-span"> {{data.pod}}</span></td>								
								<td class="width_12"><span tooltip="{{data.dischargeDT}}"
									class="tool-tip-span"> {{data.dischargeDT}}</span></td>
         <td class="width_12"><span tooltip="{{data.sailingdate}}"
         class="tool-tip-span"> {{data.sailingdate}}</span></td>
         
								<td class="width_12"><span tooltip="{{data.containerNo}}"
									class="tool-tip-span"> {{data.containerNo}}</span></td>
								<td class="width_12"><span tooltip="{{data.customer}}"
									class="tool-tip-span">{{data.customer}}</span></td>
								<td class="width_12"><span tooltip="{{data.actualVoyage}}"
									class="tool-tip-span">{{data.actualVoyage}}</span></td>
								<td class="width_12"><span tooltip="{{data.exvoyage}}"
									class="tool-tip-span">{{data.exvoyage}}</span></td>


								<td class="width_12"><span tooltip="{{data.noofday}}"
									class="tool-tip-span">{{data.noofday}}</span></td>
							</tr>
						</tbody>
					</table>
				</div>
    
    
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
  </form>
	</div>
</div>