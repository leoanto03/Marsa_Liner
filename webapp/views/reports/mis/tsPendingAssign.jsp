<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a>Transhipment</a></li>
					<li><a>Report</a></li>
				<li><a>Pending Allocation</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tsreportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
				 
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>

							<div class="form-group ">
								<label class="col-md-5 control-label">INVOICE FROM DT</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="fromdateDate">
										<input type="text" class="form-control input-sm"
											name="fromdate" id="fromdate" ng-model="translo.fromdate"
											placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
											validation="date_euro_long" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							 
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
					  
							<div class="form-group ">
								<label class="col-md-5 control-label">INVOICE TO DT</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date" id="todateDate">
										<input type="text" class="form-control input-sm" name="todate"
											id="todate" ng-model="translo.todate"
											placeholder='dd/mm/yyyy' friendly-name="TO DATE"
											validation="date_euro_long" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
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
										<!--    <button class="btn btn-success" type="button" ng-click="getData()">
           <i class="fa fa-save"></i>
           Submit
          </button> -->
										<button class="btn btn-info" type="button" ng-click="reset()">
											<i class="fa fa-close"></i> Reset
										</button>
										<button class="btn btn-primary"
											data-ng-click="pendingAssignContainer(tsreportForm);" type="button">
											<i class="fa fa-file-excel-o"></i> PENDING ALLOCATION CONTAINER
										</button>
										<button class="btn btn-primary"
											data-ng-click="pendingAssign(tsreportForm);" type="button">
											<i class="fa fa-file-excel-o"></i> PENDING ALLOCATION LOADINGS
										</button>
										
										<button class="btn btn-primary"
											data-ng-click="Mismatching(tsreportForm);" type="button">
											<i class="fa fa-file-excel-o"></i> TRANSHIPMENT FREIGHT TRANSFER A/C -MIS MATCHING
										</button>
										
										<div class="excel"></div>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
		 
	</div>
</div>