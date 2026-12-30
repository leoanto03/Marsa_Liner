<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default panel-default-form">
			<!-- <div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
		    <li>
		     <a>Sales</a>
		    </li>
		    <li>
		     <a>Customer Service Department</a>
		    </li>
		    <li>
		     <a x-ui-sref="app.salesmarketing.vesselallocation">Vessel Allocation</a>
		    </li>
		    <li>
		     <a x-ui-sref="">Add</a>
		    </li>
		   </ol> -->
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="vesselAllocationForm" novalidate>
								<div class="row">
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-4">
												<div class="form-group">
										            <label class="col-md-4 control-label">Vessel<span style="color: red;">*</span></label>
										            <div class="col-md-6">
												        <selectivity  list="vesselList" property="vesselAllocationobj.vesselCode" id="vesselCode" object="vessel"></selectivity>
										            </div>
											    </div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
										            <label class="col-md-4 control-label">Voyage<span style="color: red;">*</span></label>
										            <div class="col-md-6">
												        <selectivity  list="voyageList" property="vesselAllocationobj.charterTermsVoyage" id="charterTermsVoyage"></selectivity>
										            </div>
											     </div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
											        <label class="col-md-4 control-label">Sector</label>
											        <label class="col-md-1 control-label" ng-if="vesselAllocation.isEdit"></label>
											        <div class="col-md-6">
											          <label class="col-md-7 control-label text-left">{{vesselAllocationobj.sectorName}}</label>
											        </div>
											     </div>
											</div>
										</fieldset>
									</div>
								</div>
								<div class="row">
							     <div class="col-sm-12 col-md-12 col-lg-12">
							      <div class="content well">
							       <div ng-repeat="(tIndex, table) in vesselAllocationobj.tables">
							        <div class="row padding-top-15">
							         <div class="col-md-12">
							          <table class="table table-bordered">
							           <thead>
							            <tr style="background-color: #eee;">
							             <th></th>
							            	<th style="text-align: center;">POL</th>
							            	<th style="text-align: center;">POD</th>
							            	<th style="text-align: center;">SLOT</th>
							            	<th style="text-align: center;">TEUS</th>
							            	<th style="text-align: center;">RATE/TEUS</th>
							            	<th style="text-align: center;">WEIGHT</th>
							            	<th style="text-align: center;">RATE/WEIGHT</th>
							            </tr>
							           </thead>
							           <tbody ng-repeat="(trIndex, row) in table.row">
							            <tr>
							             <td class="padding-both-side-2">
							              <input type="checkbox" ng-model="row.section" id="section">
							             </td>
							             <td class="control-group">
							             	<selectivity  list="polList" property="row.pol" id="pol{{trIndex+1}}"></selectivity>
										</td>
							             <td class="padding-both-side-2">
									        <selectivity  list="podList" property="row.pod" id="pod{{trIndex+1}}"></selectivity>
										</td>
							             <td class="padding-both-side-2">
									        <selectivity  list="slotList" property="row.slotName" id="slotName{{trIndex+1}}"></selectivity>
										</td>
										<td class="padding-both-side-2">
										<input type="text"
											class="text-right form-control input-sm" name="teus"
											ng-model="row.teus"
											ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0" required>
										</td>
										<td class="padding-both-side-2"><input type="text"
											class="text-right form-control input-sm" name="rateteus"
											ng-model="row.rateteus"
											ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0" required>
										</td>
										<td class="padding-both-side-2"><input type="text"
											class="text-right form-control input-sm" name="weight"
											ng-model="row.weight"
											ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0" required>
										</td>
										<td class="padding-both-side-2"><input type="text"
											class="text-right form-control input-sm" name="rateweight"
											ng-model="row.rateweight"
											ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0" required>
										</td>
							          </tr>
							        </tbody>
							      </table>
						          <button ng-click="addRow(table,[])" class="btn btn-primary" ng-disabled="userForm{{$index}}.$invalid" type="button">
						           <i class="fa fa-plus"></i>
						          </button>
						          <button ng-click="removeRow(table)" class="btn btn-danger" ng-disabled="userForm{{$index}}.$invalid" type="button">
						           <i class="fa fa-trash-o"></i>
						          </button>
							    </div>
							   </div>
						        <div class="form-actions">
							     <div class="row">
							      <div class="col-md-12">
							      	<button class="btn btn-success"
										ng-if="!vesselAllocationValidate.isEdit" type="submit" ng-click="save(vesselAllocationForm,vesselAllocationobj,vesselAllocationValidate)">
										<i class="fa fa-save"></i> Save
									</button>
									<button class="btn btn-success"
										ng-if="vesselAllocationValidate.isEdit" type="submit" ng-click="save(vesselAllocationForm,vesselAllocationobj,vesselAllocationValidate)">
										<i class="fa fa-save"></i> Update
									</button>
									<button class="btn btn-danger" ng-click="cancel()" type="button">
										<i class="fa fa-close"></i> Cancel
									</button>
							      </div>
							     </div>
							    </div>
							  </div>
							</div>
						  </div>
						</div>
					</form>
				   </div>
			   </article>
		    </div>
	    </section>
	 </div>
   </div>
</div>