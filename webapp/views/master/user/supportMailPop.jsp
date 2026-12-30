
<style>
.ngdialog-overlay {
	
}
 .ngdialog{
    z-index: 1000;
 }
 .selectivity-backdrop{
 	z-index: 0;
 }
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 70%;
	position: absolute;
	top: 20%;
	right: 5%;
	left: 5%;
	margin: 0 auto;
}
</style>
<div class="panel panel-default panel-default-form"
	style="border: 0px solid Red">
	<div class="panel-heading panel-heading-form font-bold">
		<ol class="breadcrumb inline-block padding-left-10"
			style="border: 0px solid Red">
			<li><a>Master</a></li>

			<li><a x-ui-sref="app.master.phc.container">user</a></li>
			<li><a x-ui-sref="app.master.phc.phcContainerAdd">Support
					Mail</a></li>
		</ol>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" name="supportMailPopForm1" role="form"
			novalidate method="post">
			<div class="row">
				<div class="col-sm-12 col-md-12">
						<div class="col-lg-6 col-md-6">
							<div class="form-group">
								<label class="col-md-4 control-label"> Date </label>
								<div class="col-md-8">
									<div class="input-group input-append date">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="supportMailPop.mailDate"
											name="mailDate" id="mailDate" 
											readonly> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Subject </label>
								<div class="col-md-8">
									<input type="text" class="text-left form-control input-sm"
										name="subject" ng-model="supportMailPop.subject" readonly>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Status
								</label>
								<div class="col-md-8">
									<selectivity list="statusList"
										property="supportMailPop.popStatus" id="popStatus"
										name="popStatus" ng-model="supportMailPop.popStatus"
										
										></selectivity>
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Start Date
								</label>
								<div class="col-md-8">
								<div class="input-group input-append date" id="startDate">
	                									<input type="text" class="form-control input-sm" name="startDate"
	                									placeholder="dd/mm/yyyy" id="txtstartDate" ng-model="supportMailPop.startDate"
	                									 />
	                									<span class="input-group-addon add-on">
	                        								<span class="glyphicon glyphicon-calendar"></span>
	                    								 </span>
			                     				    </div>
								<!-- <div class="input-group input-append " id="tb_fromDate">
          <input type="text" class="form-control input-sm"
           placeholder="dd/mm/yyyy" ng-model=""
           name="startDate" id="startDate" >
          <span class="input-group-addon add-on"> <span
           class="glyphicon glyphicon-calendar"></span>
          </span>
         </div> -->
								
									<!-- <div class="input-group input-append date" id="tb_fromDate">
			          <input type="text" class="form-control input-sm" name="startDate" id="txtCashbankPmtDate"
			          ng-model="supportMailPop.startDate" placeholder='dd/mm/yyyy' 
			           friendly-name="Start Date" />
			          <span class="input-group-addon add-on">
			           <span class="glyphicon glyphicon-calendar"></span>
			          </span>
			        </div> -->
								</div>
							</div>
							
						</div>
						<div class="col-lg-6">
							<div class="form-group">
								<label class="col-md-4 control-label"> Sender </label>
								<div class="col-md-8">
									<input type="text" class="text-left form-control input-sm"
										name="sender" ng-model="supportMailPop.sender" readonly>
								</div>
							</div>
							<div class="form-group">
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Issue Type
								</label>
								<div class="col-md-8">
									<selectivity list="issueTypeList"
										property="supportMailPop.issueType" id="issueType"
										name="issueType" ng-model="supportMailPop.issueType"
										 
										></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Assigned To
								</label>
								<div class="col-md-8">
									<selectivity list="assignedToList"
										property="supportMailPop.popAssignedTo" id="popAssignedTo"
										name="popAssignedTo" ng-model="supportMailPop.popAssignedTo"
										 
										></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> End Date
								</label>
								<div class="col-md-8">
									<div class="input-group input-append date" id="endDate">
	                									<input type="text" class="form-control input-sm" name="endDate"
	                									placeholder="dd/mm/yyyy" id="txtendDate" ng-model="supportMailPop.endDate"
	                									 friendly-name="End Date" validation="required"/>
	                									<span class="input-group-addon add-on">
	                        								<span class="glyphicon glyphicon-calendar"></span>
	                    								 </span>
			                     				    </div>
								</div>
							</div>
							
							
						</div>
				</div>
				<div class="col-sm-12 col-md-12">
							<div class="form-group">
								<label class="col-md-2 control-label">
									Resolution/Remarks
								</label>
								<div class="col-md-10">
									<textarea rows="3" cols="100" name="resolution" id="resolution"
										ng-model="supportMailPop.resolution">
							</textarea>
								</div>
							</div>
							</div>
							
			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success" type="button"
							ng-click="check(supportMailPopForm1)">
							<i class="fa fa-save"></i> Update
						</button>

						<button class="btn btn-danger" ng-click="cancel()" type="button">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</form>


	</div>