 <%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body form-horizontal">
   <div class="row book-widget-row">
    <div class="col-sm-12 col-md-4 col-lg-4">
     <fieldset>
      <div class="form-group">
       <label class="col-md-5 control-label">Agent </label>
		       <div class="col-md-6 inputGroupContainer">
		<selectivity list="agentList" property="claim.agent"
										id="agent" form-name="agentCorrectionForm"
										validation="required" friendly-name="agent" name="agent"
										ng-model="claim.agent"></selectivity>							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
										<label class="col-md-5 control-label">From Date</label>
										<div class="col-md-6 inputGroupContainer">
											<ng-bs3-datepicker data-ng-model="claim.fromDate"
												date-format="DD/MM/YYYY" />
										</div>
									</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
							<div class="form-group">
										<label class="col-md-5 control-label">To
											Date </label>
										<div class="col-md-6 inputGroupContainer">
											<ng-bs3-datepicker data-ng-model="claim.toDate"
												date-format="DD/MM/YYYY" />
										</div>
									</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
				
				  <div class="form-group">
                      <label class="col-md-5 control-label">Status </label>
		            <div class="col-md-6 inputGroupContainer">
	 					<selectivity list="statusList" property="claim.status"
										id="status" form-name="agentCorrectionForm"
								          friendly-name="status" name="status"
										ng-model="claim.status"></selectivity>							
										</div>
						</div>
							</fieldset>
				</div>


			</div>
			

			
			<div align="center" class="form-actions">	
				<div class="row text-center">
					<div class="col-md-12 ">
					
		<!-- <div class="col-md-1">
			<span class="padding-left-10" style=" margin-left: auto;">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo('Arrival_Report','vessel Arrival Report Help')">  Help video</a>	         	
		    </span>
		   
	   </div> -->
	                 <%--  <security:authorize access="hasRole('${form_code}_${search}')">  --%>
					
					<button class="btn btn-primary" data-ng-click="exportExcel()">
										<span class="fa fa-file-excel-o"> Export to Excel</span> <a
											id="bookingreport" stype="display:none"
											href="filePath/ClaimsforunbudgetedcostList.xlsx"
											download="ClaimsforunbudgetedcostList.xlsx"></a>
									</button>
						 <%-- </security:authorize>  --%>
						 <%-- <security:authorize access="hasRole('${form_code}_${upload}')">
						
						<button class="btn btn-danger" type="button" style=" background-color: blueviolet; border-color: blueviolet;" ng-click="fileUpload()">
        Upload
       </button></security:authorize> --%>
					<button class="btn btn-danger" class="btn btn-success"
							ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
						
					</div>
				</div>
			</div>
			
		</div>
	</div>
