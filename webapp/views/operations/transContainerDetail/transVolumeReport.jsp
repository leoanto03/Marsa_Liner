<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tsvolumreportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						<div class="form-group">
								<label class="col-md-5 control-label">EX-VESSEL</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="translo.exvessel"
										id="exvessel_id" ng-model="translo.exvessel" name="exvessel_id"
										friendly-name="VESSEL" form-name="tsvolumreportForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">VESSEL</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="translo.vessel"
										id="vessel_id" ng-model="translo.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="tsvolumreportForm"></selectivity>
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
								<label class="col-md-5 control-label">EX-VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="exvoyageList" property="translo.exvoyage"
										id="exvoyage_id" ng-model="translo.exvoyage" name="exvoyage_id"
										friendly-name="VOYAGE" form-name="tsvolumreportForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="translo.voyage"
										id="voyage_id" ng-model="translo.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="tsvolumreportForm"></selectivity>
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
										form-name="tsvolumreportForm"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">POT ISO CODE</label>
								<div class="col-md-7">
									<selectivity list="portIsoList" property="translo.portIso"
										id="portIso_id" ng-model="translo.portIso" name="portIso_id"
										validation="required" friendly-name="PORT"
										form-name="tsvolumreportForm"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">CUSTOMER</label>
								<div class="col-md-7">
									<selectivity list="customerList" property="translo.customer"
										id="customer_id" ng-model="translo.customer" name="customer_id"
										validation="required" friendly-name="PORT"
										form-name="tsvolumreportForm"></selectivity>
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
										 
										<button class="btn btn-info" type="button" data-ng-click="reset()">
											<i class="fa fa-close"></i> Reset
										</button>
                                                 <button  class="btn btn-primary"
                                            data-ng-click="excel()"
                                        type="button">
                                        <i class="fa fa-excel"></i> Export Excel
                                        </button>
                                        <div class="excelfile"></div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
	
		</div>
		
  </form>
	</div>
</div>