<style>
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 850px;
	position: center;
	top: 10%;
	left: 0px;
	margin-top: -100px;
}

</style>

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
      <h2>
       <spring:message code="label.itemproperties.itemProperties"></spring:message>
      </h2>
     </header>
     <div role="content">
      <div class="widget-body">
       <form class="form-horizontal" name="itemPropertiesAddForm" novalidate method="post">
        <div class="row">
         <div class="col-sm-12 col-md-12 col-lg-12">
         	 <div class="col-sm-5 col-md-5 col-lg-5">
         	 	<fieldset>
				<div class="form-group">
				<label class="col-md-6 control-label">
				<spring:message code="label.property.type"></spring:message><spring:message code="label.asterisk.symbol"></spring:message></label>
				<div class="col-md-6">						   												   						
				<select class="form-control journalVoucher-textBox" validation="required" friendly-name="Property Type"
		          ng-model="itemPropertiesObj.propertyTypeId" data-ng-options="propertyValues.propertyTypeId as propertyValues.propertTypeName for propertyValues in propertyList"
	              name="propertyTypeId" id="propertyTypeId" ng-change="getDefaultValues(itemPropertiesObj.propertyTypeId)">
	            <option value="">Select</option>
				</select>						   						
				</div>
				</div>			
	         </fieldset>
         	 </div>
         	 <div class="col-sm-5 col-md-5 col-lg-5">
         	 	<fieldset>
				<div class="form-group">
				<label class="col-md-6 control-label">Type<spring:message code="label.asterisk.symbol"></spring:message></label>
				<div class="col-md-6">						   												   						
				<select class="form-control journalVoucher-textBox" validation="required" friendly-name="Type"
		          ng-model="itemPropertiesObj.typeId" data-ng-options="typeValues.typeId as typeValues.typeName for typeValues in typeList"
	              name="typeId" id="typeId">
	            <option value="">Select</option>
				</select>						   						
				</div>
				</div>			
	         </fieldset>
         	 </div>
         </div><br>
         <div class="col-sm-12 col-md-10 col-lg-10">
         	<br> <div class="col-sm-12 col-md-6">
			 <div class="form-group"  id="nameProp" style = "display: none">
			  <label class="col-md-6 control-label">
				<spring:message code="label.propname"></spring:message><spring:message code="label.asterisk.symbol"></spring:message></label>
				<div class="col-md-6">
				<input type="text" class="form-control input-sm" 
					name="propName" id="propName"
					data-ng-model="itemPropertiesObj.propName">
				</div>
			 </div>
			</div>
			<div class="col-sm-12 col-md-6">
			<div class="form-group"  id="lengthProp" style = "display: none">
			  <label class="col-md-6 control-label">
				<spring:message code="label.length"></spring:message>						  					
				</label>
				<div class="col-md-6">
				<input type="text" class="form-control input-sm" 
				name="<spring:message code="label.length"></spring:message>"
				data-ng-model="itemPropertiesObj.propLength" ng-pattern-restrict="{{numExp}}">
				</div>
		   </div>
			</div>
			
			<div class="col-sm-12 col-md-6">
			<div class="form-group"  id="valProp" style = "display: none">
			  <label class="col-md-6 control-label">
				<spring:message code="label.val"></spring:message>	  					
				</label>
				<div class="col-md-6">
				<textarea class="form-control input-sm" id="txtId" style="resize: none;width: 150px;"
            name="<spring:message code="label.val"></spring:message>"
            data-ng-model="itemPropertiesObj.propValue"></textarea>            
				</div><label class="col-md-6 control-label"></label>
		   </div>
			</div>
        </div>
        <div class="col-sm-12 col-md-10 col-lg-10" >        	
		 <div class="col-sm-12 col-md-6" id="defaultProp" style = "display: none">	
		 <div class="form-group"  >
		 <label class="col-md-6 control-label">
				<spring:message code="label.default.value"></spring:message>						  					
				</label>
				<div class="col-md-6">
		 			<input type="text" class="form-control input-sm" name="Name" data-ng-model="itemPropertiesObj.defaultsValue">
  				</div>
  		</div>
  		</div>
		 
		 <div class="col-sm-12 col-md-6">	
		 <div class="form-group" id="defaultDropDownProp" style = "display: none">
            	<label class="col-md-6 control-label">
				<spring:message code="label.default.value"></spring:message>						  					
				</label>
				<div class="col-md-6">
		 			<input type="text" class="form-control input-sm" name="Name" data-ng-model="itemPropertiesObj.defaultsValue">
  				</div>
           </div>
		 </div>
		 <div class="col-sm-12 col-md-6" >
			 <div class="form-group" id= "mandiVal" style = "display: none">
            <label class="col-md-6 control-label"> <spring:message
              code="label.is.manditory"></spring:message><spring:message
              									code="label.asterisk.symbol"></spring:message>
            </label>
            <div class="col-md-6">
             <div class="checkbox">
              <label> <input type="checkbox"
               class="checkbox style-0"
               data-ng-model="itemPropertiesObj.manditory"
               data-ng-true-value="'Y'" data-ng-false-value="'N'">
               <span></span>              </label>
             </div>
            </div>
           </div>
	    </div> 
     </div>
         
         <div class="col-sm-12 col-md-10 col-lg-10" id="numberDisplay" style = "display: none">  
           <div class="col-sm-12 col-md-6">     
         <div class="form-group"  id="nameNumProp" style = "display: none">
			 <label class="col-md-6 control-label"> Name<spring:message code="label.asterisk.symbol"></spring:message>				  					
			 </label>
				<div class="col-md-6">
				 <input type="text" class="form-control input-sm" 
					name="propName" id="propName" data-ng-model="itemPropertiesObj.propName">
				</div>
		</div>
		</div>
		
		<div class="col-sm-12 col-md-6">
			<div class="form-group"  id="decimalvalProp" style = "display: none">
			  <label class="col-md-6 control-label"> Length					  					
			  </label>
				<div class="col-md-6">
				<input type="text" class="form-control input-sm" 
				name="Name" data-ng-model="itemPropertiesObj.propLength">				
				</div>
		    </div>
		</div>
		</div>
		<div class="col-sm-12 col-md-10 col-lg-10" id="numberDisplays" style = "display: none">
		<div class="col-sm-12 col-md-6">
			<div class="form-group"  id="decimalvalProps" style = "display: none">
			  <label class="col-md-6 control-label"> Decimal Value	<spring:message code="label.asterisk.symbol"></spring:message>				  					
			  </label>
				<div class="col-md-6">
				 <input type="text" class="form-control input-sm" name="Name" 
				 data-ng-model="itemPropertiesObj.defaultsValue">				
				</div>
		    </div>
		</div>
		<div class="col-sm-12 col-md-6">
			<div class="form-group"  id="decimalvalPropes" style = "display: none">
			  	<label class="col-md-6 control-label">
				<spring:message code="label.default.value"></spring:message>						  					
				</label>
				<div class="col-md-6">
		 			<input type="text" class="form-control input-sm" name="Name" data-ng-model="itemPropertiesObj.defaultsValue">
  				</div>
		    </div>
		</div>
        </div>
        
        <div class="col-sm-12 col-md-10 col-lg-10" id="dateDisplay" style = "display: none">
      <div class="form-group"  id="nameProps" style = "display: none">
		<label class="col-md-6 control-label"> Property Name				  					
		</label>
			<div class="col-md-6">
			 <input type="text" class="form-control input-sm" name="propName" id="propName" style=" width: 135px;" 
			 data-ng-model="itemPropertiesObj.propName">
			</div>
	  </div>
			 
	   <div class="col-sm-12 col-md-6" style=" margin-left: 170px; ">
	    	<label class="col-md-6 control-label">
				<spring:message code="label.default.value"></spring:message>					  					
				</label>
				<div class="col-md-6">
		 			<input type="text" class="form-control input-sm" name="Name" data-ng-model="itemPropertiesObj.defaultsValue">
  				</div>
		</div>			 	   
	  </div>
        
        <div class="col-sm-12 col-md-10 col-lg-10" id="dateDefDisplay" style = "display: none">
	    <div class="col-sm-12 col-md-6" style=" margin-left: 172px; ">
		<div class="form-group" id= "mandiVal">
          <label class="col-md-6 control-label"> <spring:message code="label.is.manditory"></spring:message>
          </label>
            <div class="col-md-6">
             <div class="checkbox">
              <label> <input type="checkbox" class="checkbox style-0"
               data-ng-model="itemPropertiesObj.manditory" data-ng-true-value="'Y'" data-ng-false-value="'N'">
               <span></span>  </label>
             </div>
            </div>
           </div>
	    </div>			 
       </div>
       </div>
        </div>         
			<div class="form-actions">
         <div class="row">
          <div class="col-md-12">
           <button class="btn btn-success" type="button"
            data-ng-click="validate(itemPropertiesAddForm,itemPropertiesObj)" data-ng-if="!isEdit">
            <i class="fa fa-save"></i>
            <spring:message code="label.save"></spring:message>
           </button>
           <button class="btn btn-success" type="button"
            data-ng-click="validate(itemPropertiesAddForm,itemPropertiesObj)"
            data-ng-if="isEdit == true">
            <i class="fa fa-save"></i>
            <spring:message code="label.update"></spring:message>
           </button>
           <button class="btn btn-info" type="button"
            data-ng-click="reset(itemPropertiesAddForm)">
            <i class="fa fa-undo"></i>
            <spring:message code="label.reset"></spring:message>
           </button>
           <button class="btn btn-danger" type="button"
            data-ng-click="cancel()">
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