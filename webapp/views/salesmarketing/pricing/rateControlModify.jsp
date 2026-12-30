<style>
.multiselect {
width:179px
}

</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					 
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
								 	
										 <select ng-model="pol" multiple="multiple"
            				  id="pol"  name="pol" ng-options="option for option in portList">
        						 </select>
         
								</div>
							</div>
							
							 
						</fieldset>
					</div>
					
					
				
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									 	
											
										 <select ng-model="pod" multiple="multiple"
              id="pod"  name="pod" ng-options="option for option in portList">
         </select>
								</div>
							</div>
							
								 
						
						</fieldset>
					</div>
						<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						 
								<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="ratecontrol.todate"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
						</div>
				</div>
				<div class="pull-right">
					<div class="row">
						<div class="col-md-12 ">

 <button class="btn btn-danger" ng-click="cancel()"
           type="button">
           <i class="fa fa-close"></i> Cancel
          </button>
						 


					 	<button class="btn btn-success" type="button"
								tooltip="EXTEND A QUOTE" ng-click="createnewQuote('extendquote')">
								EXTEND A RATE</button> 

 


						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		> 

	<div class="panel-heading panel-heading-form font-bold" >
			<ol class="breadcrumb padding-left-0">
				<li><a>EXTEND A RATE</a></li>
			</ol>
		</div>
		
	 
		<div class="">
			<table class="table table-striped b-t b-light" border=1>
				<tr>
					<th colspan=1 class="width_1 text-center">     <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" ng-model="selectall" ng-click="selectAll(selectall)" >
         <i></i>
        </label></th>
					<th colspan=1 class="width_10 text-center">RATE CONTROL#</th> 
					<th colspan=1 class=" width_10 text-center">POL</th>
					<th colspan=1 class="width_10 text-center">POD</th>
					<th colspan=1 class="width_10 text-center">VALID FROM</th>
					<th colspan=1 class="width_10 text-center">VALID TILL</th>
 					<th colspan=1 class="width_20 text-center">VALID TILL
					<div class="input-group input-append date"
								id="validtilldate">
								<input type="text" class="form-control input-sm"
									name="validtill" id="validtill"
									ng-model="validtill" placeholder='dd/mm/yyyy' /> <span
									class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span>
								</span>
							</div></th>
					</tr>
				<tbody ng-repeat="(trIndex, row) in rowCollection"
					>
					<tr>
						 <td><label class="i-checks m-b-none"> <input
								type="checkbox" ng-model="row.select" id="section{{trIndex}}" ng-click="selectone(row.select)">
								<i></i>
						</label></td>
						<td class=" width_10">
							<div class="row">
								<div class="col-xs-12">{{row.rateControlCode}}</div>
							</div>
						</td>						 
					 					 
						<td>{{row.pol}}</td>
						<td>{{row.pod}}</td>
						<td>{{row.fromdate}}</td>
						<td>{{row.todate}}</td>
 
						<td>
							<div class="input-group input-append date"
								id="subValidToDate{{trIndex}}">
								<input type="text" class="form-control input-sm"
									name="subValidTo" id="subValidTo{{trIndex}}"
									ng-model="row.endDate" placeholder='dd/mm/yyyy' /> <span
									class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span>
								</span>
							</div>
						</td>

			 

					</tr>

				</tbody>
			</table>
			<div class="text-center">
				<button ng-click="extendquot(table)" class="btn btn-sm btn-info"
					type="button" >
					<i class="fa fa-plus"></i> SAVE
				</button>
				
				
			</div>
		</div>
	</div>
</div>
