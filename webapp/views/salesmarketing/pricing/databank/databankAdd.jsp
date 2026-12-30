<style>
.multiselect {
	width: 244px !important
}
</style>
<html >

  <head>  
    <script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
   <script src="js/app/general/directives/smartCkEditor.js"></script>
<script>
 
    
    CKEDITOR.replace( 'editor1' );

  
</script>
  </head>

  <body>
 


<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="TenderCalenderForm" novalidate method="post">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-5 col-md-5 col-lg-5">
      <fieldset>
       

   
       
         	<div class="form-group" >
										  <label for="inputPassword" class="control-label col-md-6 col-lg-6">
      Service
         <span style="color: red;">*</span>
        </label>
										<div class="col-md-6">
											<selectivity list="sectorList"
												property="databank.sector"
											id="mlo_id" ng-model="databank.sector" name="mlo_id"
											validation="required" friendly-name="Sector"
											form-name="TenderCalenderForm"></selectivity>
										</div>
									</div>
        <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
       Valid From
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <ng-bs3-datepicker data-ng-model="databank.validFrom" date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
         name="validFrom"  id="validFrom"  validation="required"
          friendly-name="Valid From" />
        </div>
       </div>
<!--         <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
       End Date
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
           <ng-bs3-datepicker data-ng-model="tenderCalendar.endDate" date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
         name="endDate"  id="endDate" validation="required"
          friendly-name="End Date"/>
        </div>
       </div> -->
  
          <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
   DF OR SWAP WITH 
        
        </label>
        <div class="col-md-6">
      <selectivity list="companyList" property="databank.companyCode" id="companyCode" object="companyCode" ng-model="databank.companyCode" ></selectivity>
      
        
        </div>
       </div>
       
       
      </fieldset>
     </div>
     <div class="col-sm-5 col-md-5 col-lg-5">
      <fieldset>
           <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
      Customer
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
     	<selectivity list="mlomaster" property="databank.customer"
											id="customer" ng-model="databank.customer" name="customer"
											validation="required" friendly-name="Customer"
											form-name="TenderCalenderForm" ></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Valid Till
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
        <ng-bs3-datepicker data-ng-model="databank.validTo" date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
         name="validTo"  id="validTo" validation="required"
          friendly-name="Valid Till"/>
        </div>
       </div>

  <!--       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
    Email Address
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="tenderCalendar.emailAddress" 
         maxlength="100" name="emailAddress" validation="required"
          friendly-name="Email Address" 
           />
        </div>
       </div> -->
       
       
       
       
       
        <div class="form-group" ng-if="!isEdit">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
 File Upload 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
        <div class="input-group">
         <input type="file" class="form-control btn-primary" class="form-control input-sm" 
         validation="required" friendly-name="File Upload" name="excelfile"  ng-model="excelfile" 	form-name="TenderCalenderForm"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
        </div>
       </div>
       </div>
         <div class="form-group" ng-if="isEdit">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
 File Upload 
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
        <div class="input-group">
         <input type="file" class="form-control btn-primary" class="form-control input-sm" 
         name="excelfile"  ng-model="excelfile" 	
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
        </div>
       </div>
       </div>
       
      <!--  <div style="    padding-left: 53%;"
										ng-repeat="(tIndex, filelist) in databank.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{databank.dbCode}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div>
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
												<button class="btn btn-default input-sm" type="button" 
												ng-click="deleteuploadfiles(filelist.filename)"  data-toggle="tooltip" title="Delete file"> 
												 <i class="fa fa-trash">  </i>
											</button> 
										</div>

										

									</div> */ -->
       
						<div style="padding-left: 53%;" ng-repeat="(tIndex, filelist) in databank.files">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="filePath/{{databank.dbCode}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.dbCode!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.dbCode==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
					
       
       
       
       
       
       
       
       
       
       
       
       
	 <!-- <div class="col-sm-5 col-md-5 col-lg-5">
							<div class="form-group">	
							
								<label class="col-md-6 ">File Upload 
									 </label>						
							<label class="control-label col-md-6 col-lg-6">File Upload </label>
								<div class="col-md-3">
								<div class="input-group">
								 <input type="file" class="form-control btn-primary" class="form-control input-sm" name="excelfile"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							</div> -->
   
      
      </fieldset>
     </div>
       
    
<!--         <div class="form-group">
        <label>
Agreement Details
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-12">
         <textarea class="form-control input-sm " ng-model="databank.remarks" 
      class="custom-scroll width_250 resize-none" rows="4" columns="4"   maxlength="250" name="remarks" 
        validation="required" friendly-name="Agreement Details"
											form-name="TenderCalenderForm"  >
          </textarea>
        </div>
       </div> -->
       <br> <br> <br>
<!--        <div class="form-group ">
								<label class="col-md-3 control-label" style="
    padding-left: 90px;     margin-left: -50px;
    ">Agreement Details    <span style="color: red;">*</span></label>
								<div class="col-md-7">
					       <textarea class="form-control input-sm " ng-model="databank.remarks" 
      class="custom-scroll width_250 resize-none" rows="4" columns="4"   maxlength="250" name="remarks" 
        validation="required" friendly-name="Agreement Details"
											form-name="TenderCalenderForm"  >
          </textarea>
							</div>
							</div> --><br> <br> <br>
						<div class="row book-widget-row">
			<div class="col-sm-12 col-md-2 col-lg-2">
			</div>
			<div class="col-sm-12 col-md-8 col-lg-8">
		        			<label class="col-md-2 control-label">Agreement Details<span style="color: red;">*</span> </label>
		        				<div class="col-md-9" >
		        					<div class="btn-toolbar" data-role="editor-option" data-target="#editor">
				                			<!-- <textarea data-smart-ck-editor class="form-control input-sm" name="details" id="details" data-ng-model="manageEvent.details" data-message-id="details" ></textarea> -->
				                			
				                			<textarea cols="100" id="editor1" name="editor1" rows="20" data-ng-model="databank.remarks" data-message-id="mailcontent"  ></textarea>
				                			<br>			
									</div>
		        				</div>
		        				</div>
		        				<div class="col-sm-12 col-md-2 col-lg-2">
			</div>
		        	</div>	
  <!--       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
    Email Address
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="tenderCalendar.emailAddress" 
         maxlength="100" name="emailAddress" validation="required"
          friendly-name="Email Address" 
           />
        </div>
       </div> -->

      
       
      
     
   
     </div>
    
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="save(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" ng-if="isEdit" type="button" class="btn btn-success" ng-click="update(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button"  ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       
       <button class="btn btn-danger" type="reset" class="btn btn-success"  ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
  </body>

</html>