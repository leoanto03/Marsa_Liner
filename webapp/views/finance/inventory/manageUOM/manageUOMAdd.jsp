
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<div>
 <section data-widget-grid id="widget-grid">
  <div class="row">
   <article class="col-sm-12">
    <div data-jarvis-widget id="standard-datatable-widget"
     data-widget-color="sttropaz">
     <header class="ngdialog-header">
      <span class="widget-icon"> <i class="fa fa-table"></i>
      </span>
      <h2 ng-if="!isEdit">
       Add Unit of Measurement
      </h2>
       <h2 ng-if="isEdit">
       Edit Unit of Measurement
      </h2>
     </header>
     <div role="content">
      <div class="widget-body">
          <form name="ManageUoMForm" class="form-horizontal">
       
        <div class="row">
         <div class="col-sm-12 col-md-10 col-lg-10">
          <fieldset>
          
           <div class="form-group">
            <label class="col-md-6 control-label"> Unit of Measure<span style="color: red;">*</span>
            </label>
            <div class="col-md-6">
             <input type="text" class="form-control input-sm"
              id="uomName" name="Unit of Measurement" ng-model="manageUomData.uomName"
               validation="required|max_len:25" friendly-name="Unit of Measure"/>
            </div>
           </div>
           
           <div class="form-group">
		   <label class="col-md-6 control-label">
			Description				  					
		   </label>
			<div class="col-md-6">						   												   						
			<textarea class="text-left form-control input-sm resize-none" rows="3" cols="25"
              name="Description" validation="max_len:250" ng-model="manageUomData.uomDescription"  
             friendly-name="Description"> </textarea>						   						
			</div>
		</div>	
		
           <div class="form-group">
            <label class="col-md-6 control-label"> Rounding Precision 
            </label>
            <div class="col-md-6">
             <input type="text" class="form-control input-sm text-right" placeholder="0.0"
              name="Rounding Precision" ng-model="manageUomData.roundPrecision"
              validation="numeric|max_len:5" friendly-name="Rounding Precision "/>
            </div>
           </div>
           
           <div class="form-group">
            <label class="col-md-6 control-label"> Is Active 
            </label>
            <div class="col-md-5">
			 <div class="checkbox">
				<label> <input type="checkbox"
				 class="checkbox style-0" ng-model="manageUomData.isPositive">
				<span></span> </label>
			 </div>
			</div>
           </div>
           
          </fieldset>
         </div>
        </div>
        <div class="form-actions">
         <div class="row">
          <div class="col-md-12">
           <button class="btn btn-success" type="button" data-ng-model="add"
            data-ng-if="!isEdit"
            data-ng-click="validate(ManageUoMForm)" class="btn btn-success">
            <i class="fa fa-save"></i> <spring:message code="label.save"></spring:message>
           </button>
           <button class="btn btn-success" type="button"
            data-ng-if="isEdit == true" class="btn btn-success"
            ng-click="validate(ManageUoMForm)">
            <i class="fa fa-save"></i> <spring:message code="label.update"></spring:message>
           </button>
           <button type="reset" class="btn btn-info"
            data-ng-if="!isEdit" ng-click="reset(ManageUoMForm)">
            <i class="fa fa-undo"></i>
            <spring:message code="label.reset"></spring:message>
           </button>
           <button class="btn btn-info" type="button"
            class="btn btn-success" data-ng-if="isEdit"
            data-ng-click="resetEdit(ManageUoMForm);">
            <i class="fa fa-undo"></i>
            <spring:message code="label.reset"></spring:message>
           </button>
           <button class="btn btn-danger" type="reset"
            class="btn btn-success" ng-click="cancel()">
            <i class="fa fa-close"></i>
            <spring:message code="label.cancel"></spring:message>
           </button>
          </div>
         </div>
        </div>
       </form>
      </div>
      <!-- end widget content -->
     </div>
     <!-- end widget div -->
    </div>
    <!-- end widget -->
   </article>
   <!-- WIDGET END -->
  </div>
 </section>
</div>