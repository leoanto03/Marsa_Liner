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
								<label class="col-md-5 control-label">VESSEL</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="translo.vessel"
										id="vessel_id" ng-model="translo.vessel" name="vessel_id"
										></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">CONTAINER NO</label>
								<div class="col-md-7 ">
									
										<input type="text" class="form-control input-sm"
											name="containerNo" id="containerNo" ng-model="translo.containerNo"											
											 /> 
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="translo.voyage"
										id="voyage_id" ng-model="translo.voyage" name="voyage_id"
										></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">CUSTOMER</label>
								<div class="col-md-7">
									<selectivity list="mloList" property="translo.customer"
										id="customer_id" ng-model="translo.customer" name="customer_id"
										></selectivity>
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
										  ></selectivity>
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
											<i class="fa fa-search"></i> Search
										</button>
										<button class="btn btn-info" type="reset">
											<i class="fa fa-close"></i> Reset
										</button>
          
                                        <button  class="btn btn-primary"
                                        id="exportXl"   data-ng-click="excel();"
                                        type="button">
                                        <i class="fa fa-print"></i> Export Excel
                                        </button>
											<button class="btn btn-success" type="button" ng-click="insertData()" ng-show="rowCollection.length>0">
											<i class="fa fa-save"></i> Save
										</button>
										
											<button class="btn btn-warning" type="button" ng-click="bulkapprove()" ng-show="rowCollection.length>0">
											<i class="fa fa-done"></i> Bulk Approve
										</button>
										
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
		<div class="panel-body"	>
			<div class="widget-body no-padding ">
				<div class="table-responsive ">
				<div ng-if="rowCollection.length>0"> Search: <input id="searchgrid" type="text"  /></div>
					<div id="containerCost" class="handsontable"
						style="height: 500px; overflow: scroll; overflow-x:hidden;overflow-y:hidden; z-index: 99;"></div>

				</div>
			
			</div>
		</div>
	</div>
</div>