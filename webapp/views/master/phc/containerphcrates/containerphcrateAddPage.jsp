<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
		<ol class="breadcrumb inline-block padding-left-0">
		<li><a>Master</a></li>
		<li><a x-ui-sref="app.master.phc">PHC</a></li>
		<li><a x-ui-sref="app.master.phc.rates">Container PHC Rates</a></li>
		<li><a>Add</a></li>
		</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="ContainerRateMasterForm"  novalidate method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>    					     
							<div class="form-group">
								<label class="col-md-4 control-label" ng-if="ContainerRateMasterData.edit">PHC Rate Id </label> 
								<label class="col-md-1 control-label" ng-if="ContainerRateMasterData.edit">{{ContainerRateMasterData.phc_rate_id}}</label>
								<div class="col-md-5">
								</div>
							</div>   
							<div class="form-group">
       							<label class="col-md-4 control-label">Location <span style="color: red;">*</span> </label>
		      				    <div class="col-md-5 inputGroupContainer">
									<selectivity  list="locationList" property="ContainerRateMasterData.location" id="location_id"  ng-model="ContainerRateMasterData.location"
               name="location" form-name="ContainerRateMasterForm"
               validation="required" friendly-name="Location"></selectivity>	
								</div>
							</div>
							<div class="form-group">
       							<label class="col-md-4 control-label">PHC Container Type <span style="color: red;">*</span></label>
       							<label class="col-md-1 control-label" ng-if="ContainerRateMasterData.edit">{{ContainerRateMasterData.containertype}}</label>
		      				    <div class="col-md-5 inputGroupContainer">
									<selectivity  list="containerList" property="ContainerRateMasterData.containertype" id="container_id" ng-if="!ContainerRateMasterData.edit"  ng-model="ContainerRateMasterData.containertype"
               name="containertype" form-name="ContainerRateMasterForm"
               validation="required" friendly-name="PHC Container Type "></selectivity>										
								</div>
							</div>   					                    
							<div class="form-group">
								<label class="col-md-4 control-label"> Service <span style="color: red;">*</span></label>
								<div class="col-md-5">
									<select class="form-control input-sm"  name="Service" ng-model="ContainerRateMasterData.service" 
									 validation="required" friendly-name="Service">
										<option value="">--Select--</option>
										<option value="L">LOCAL</option>
										<option value="T">TRANSHIP MENT</option>
									</select>
								</div>
							</div>           
						</fieldset>
					</div>    
					<div class="col-sm-12 col-md-12 col-lg-6"> 
					<fieldset>                      
						<div class="form-group">
       						<label class="col-md-4 control-label"> Port ISO Code <span style="color: red;">*</span></label>
       							<label class="col-md-1 control-label" ng-if="ContainerRateMasterData.edit">{{ContainerRateMasterData.portid}}</label>
		      				<div class="col-md-5 inputGroupContainer">
								<selectivity  list="portisocodeList" property="ContainerRateMasterData.portid" id="port_id"
								ng-if="!ContainerRateMasterData.edit"  ng-model="ContainerRateMasterData.portid"
               name="portid" form-name="ContainerRateMasterForm"
               validation="required" friendly-name="Port ISO Code"></selectivity>	
							</div>
						</div>        
						<div class="form-group">
							<label class="col-md-4 control-label">Rate</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm" name="Rate"  ng-model="ContainerRateMasterData.rate"
								>					         				
							</div>
						</div>      
						<div class="form-group">
							<label for="inputPassword" class="control-label col-md-4">Document Amount</label>
							<div class="col-md-5">
								<textarea ng-model="ContainerRateMasterData.descr" name="descr" class="text-right form-control input-sm resize-none" rows="2" 
                                 ></textarea>
							</div>
						</div>   
					</fieldset>
					</div>
				</div>
				<br>  
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12"> 		           
							<button type="submit" class="btn btn-success"   ng-click="save(ContainerRateMasterForm,ContainerRateMasterData)"  ng-if="!ContainerRateMasterData.edit" >
								<i class="fa fa-save"></i>
							Save
							</button>		       
							<!-- <button type="button" class="btn btn-primary"  ng-if="!ContainerRateMasterData.edit"  ng-click="reset()">
								<i class="fa fa-reply"></i>
							Reset
							</button> -->			       
							<button type="submit" class="btn btn-success" ng-click="update(ContainerRateMasterForm,ContainerRateMasterData)" ng-if="ContainerRateMasterData.edit">
								<i class="fa fa-save"></i>
							Update
							</button>			     
							<!-- <button type="button" class="btn btn-primary"  ng-if="ContainerRateMasterData.edit"   ng-click="reset()">
								<i class="fa fa-reply"></i>
							Reset
							</button> -->		          
							<button type="reset" class="btn btn-danger"   ng-click="cancel()">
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
      
